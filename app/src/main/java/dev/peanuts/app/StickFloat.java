package dev.peanuts.app;

/**
 * Sticks: Floating and Hidden, the pure rule (TouchControls): which stick a new touch takes. It runs the host's own hit test first (input_map.c hit(): the control
 * nearest in its radii within its grab, 1.5 for a button, 1.3 for the D-pad, 1.4 for a stick), so the launcher never floats a touch the host gives a button or the D-pad.
 * Otherwise the touch floats the nearest free stick whose zone holds it: Floating, ZONE radii around the stick; Hidden and Swipe, the stick's half of the view.
 * Each stick has its own mode (the layout's stick "mode": fixed, floating, hidden, swipe; swipe for the right stick only). In these modes
 * TouchControls gives the host the sticks parked off the view and sends that pointer shifted by (parked centre − touch-down point), so the host sees it come down on
 * the stick's centre and tilts the stick from there: no host change, every host build takes it.
 * A floated touch waits for its first move (settle()): once it moves it is the stick, and a tap, lifted before it moves, goes to the game's touchscreen where it came
 * down (no stick there for the host), also on a stick's own spot. So Floating and Hidden take no tap from the game.
 * Swipe (the right stick, a camera): the stick follows the finger's speed, not its place (swipe()), and goes back to the centre once the finger rests SWIPE_REST_MS.
 * Plain Java, no Android: packer/tests/test_android_sticks.py runs StickFloatJvmTest on it.
 */
final class StickFloat {
    static final int STICK = 1, DPAD = 2;   // input_map.h NXT_*
    /** A button and the ring around it (1.5 radii, the touch feel of #2303: the middle between two buttons pressed together, else the game's touch screen)
     *  never float a stick, so a stick and the buttons next to it feel the same */
    static final float BUTTON_GRAB = 1.5f;
    /** Face buttons (A/B/X/Y: bits 0..3) and D-pad directions (bits 12..15), matching input_map.c chordable() */
    private static final long FACE_MASK = 0xFL, PAD_MASK = 0xF000L, PAD_UP = 1L << 13, PAD_DOWN = 1L << 15, PAD_LEFT = 1L << 12, PAD_RIGHT = 1L << 14;
    // shortcut: a fixed zone, in the stick's radii; a hold or a drag that starts in it is the stick's, not the game's touchscreen (a tap still reaches the game)
    // Widen it if thumbs miss the stick, narrow it if a game loses touch drags near the edges
    static final float ZONE = 2.5f;
    static final int WAIT = 0, FLOAT = 1, TAP = 2, NONE = 3;   // settle()
    /** A stick's mode, at its index in MODES (the format's names, ControlsDoc.MODES) */
    static final int FIXED = 0, FLOATING = 1, HIDDEN = 2, SWIPE = 3;
    static final String[] MODES = {"fixed", "floating", "hidden", "swipe"};
    // shortcut: a fixed scale; a finger moving one stick radius in about 100 ms (0.15 radii a 16 ms frame) tilts it fully at sensitivity 1, change it if swipes
    // feel slow or jumpy on most phones
    static final float SWIPE_SCALE = 0.15f;
    /** The time SWIPE_SCALE is measured over: a frame at 60 Hz, in ms */
    static final float SWIPE_FRAME_MS = 1000 / 60f;
    /** The shortest time between two events swipe() counts: event times are whole ms, so a shorter one says little */
    static final long SWIPE_MIN_MS = 4;
    /** Swipe: no movement for this long and the stick is back at its centre */
    static final long SWIPE_REST_MS = 60;
    /** Genshin/FPS-style Swipe smoothing: EMA time constant, concave curve, noise floor, and smooth pause decay */
    static final float SWIPE_TAU_MS = 18f, SWIPE_CURVE = 0.82f, SWIPE_EPS = 0.004f, SWIPE_DECAY = 0.45f;
    static final long SWIPE_DECAY_MS = 16L;
    /** Light concave lift for left stick so tiny thumb movements immediately clear Switch game deadzones */
    static final float LEFT_CURVE = 0.82f;
    private StickFloat() {}

    private static boolean chordable(int ka, long ba, int kb, long bb) {
        if (ka != 0 || kb != 0 || ba == 0 || bb == 0) return false;
        long u = ba | bb;
        if ((u & ~FACE_MASK) == 0) return true;
        return (u & ~PAD_MASK) == 0 && !((u & PAD_UP) != 0 && (u & PAD_DOWN) != 0) && !((u & PAD_LEFT) != 0 && (u & PAD_RIGHT) != 0);
    }

    /** Exact host hit test matching input_map.c reach()/hit(): a lone button reaches 1.0 radius; 1.0..BUTTON_GRAB only applies between two chordable buttons.
     *  Eliminates the dead ring (1.0r..1.5r) around R/ZR/R3/+ and the outer sides of A/B/X/Y where neither buttons nor Hidden/Swipe right stick responded. */
    static int hitControls(int n, int[] kind, long[] buttons, float[] cx, float[] cy, float[] r, float x, float y) {
        float[] s = new float[n];
        for (int i = 0; i < n; i++) {
            s[i] = Float.MAX_VALUE;
            if (r[i] <= 0 || kind[i] > DPAD) continue;
            float d = (float) Math.hypot(x - cx[i], y - cy[i]) / r[i], grab = kind[i] == STICK ? 1.4f : kind[i] == DPAD ? 1.3f : BUTTON_GRAB;
            if (d <= grab) s[i] = d;
        }
        int host = -1; float hd = 0;
        for (int i = 0; i < n; i++) {
            float d = s[i];
            if (d == Float.MAX_VALUE) continue;
            if (kind[i] == 0 && d > 1f) {
                boolean pair = false;
                for (int j = 0; j < n && !pair; j++) pair = j != i && s[j] < Float.MAX_VALUE && chordable(kind[i], buttons[i], kind[j], buttons[j]);
                if (!pair) continue;
            }
            if (host < 0 || d < hd) { host = i; hd = d; }
        }
        return host;
    }

    /** The host's own hit test (input_map.c hit()): the control nearest in its radii within its grab (BUTTON_GRAB for a button, 1.3 for the D-pad, 1.4 for a stick), or -1, the
     *  game's touchscreen */
    static int hit(int n, int[] kind, float[] cx, float[] cy, float[] r, float x, float y) {
        int host = -1; float hd = 0;
        for (int i = 0; i < n; i++) {
            if (r[i] <= 0) continue;
            float d = (float) Math.hypot(x - cx[i], y - cy[i]) / r[i], grab = kind[i] == STICK ? 1.4f : kind[i] == DPAD ? 1.3f : BUTTON_GRAB;
            if (d <= grab && (host < 0 || d < hd)) { host = i; hd = d; }
        }
        return host;
    }

    /** A mode's name (the layout's) as its index; Fixed for one this version does not know */
    static int mode(String name) {
        for (int i = 0; i < MODES.length; i++) if (MODES[i].equals(name)) return i;
        return FIXED;
    }

    /** The control (index) a touch down at (x, y) floats, or -1 (the host picks a button or the D-pad, or no free stick's zone holds it). taken[s]: the pointer
     *  floating stick s (0 left, 1 right), -1 when it is free. modes[s]: stick s's mode: Floating takes ZONE radii around it, Hidden and Swipe every touch on its
     *  side of mid (the view's middle), Fixed none (the host's own grab) */
    static int pick(int n, int[] kind, int[] stick, float[] cx, float[] cy, float[] r, int[] taken, float x, float y, int[] modes, float mid) {
        return pickWithHost(hit(n, kind, cx, cy, r, x, y), n, kind, stick, cx, cy, r, taken, x, y, modes, mid);
    }

    /** Chord-aware pick used by TouchControls: matches input_map.c reach() so lone right-side buttons do not create a 1.0r..1.5r dead ring */
    static int pick(int n, int[] kind, int[] stick, long[] buttons, float[] cx, float[] cy, float[] r, int[] taken, float x, float y, int[] modes, float mid) {
        return pickWithHost(hitControls(n, kind, buttons, cx, cy, r, x, y), n, kind, stick, cx, cy, r, taken, x, y, modes, mid);
    }

    private static int pickWithHost(int host, int n, int[] kind, int[] stick, float[] cx, float[] cy, float[] r, int[] taken, float x, float y, int[] modes, float mid) {
        int best = -1; float bd = 0;
        if (host >= 0 && kind[host] != STICK) return -1;
        for (int i = 0; i < n; i++) {
            if (kind[i] != STICK || r[i] <= 0) continue;
            float d = (float) Math.hypot(x - cx[i], y - cy[i]) / r[i];
            int md = modes[stick[i]];
            boolean in = md == FLOATING ? d <= ZONE : (md == HIDDEN || md == SWIPE) && (x < mid) == (cx[i] < mid);
            if (taken[stick[i]] < 0 && in && (best < 0 || d < bd)) { best = i; bd = d; }
        }
        return best;
    }

    /** A waiting touch (see above), now (dx, dy) from where it came down, ms after: FLOAT once it has moved past slop (the stick, tilted from where it came down);
     *  lifted (up) before that, TAP within tapMs (the game's touchscreen gets the tap) or NONE later (a thumb that rested and lifted: nothing); else WAIT */
    /** Swipe: the finger's movement (dx, dy, pixels) in the ms since it last moved as the stick's tilt (x right, y up, each -1..1, at most 1 long): sens × its movement
     *  in a 60 Hz frame at that speed / (SWIPE_SCALE × r), r the stick's radius. By speed, not by event: a 120 Hz screen gives events half as long, and one that comes
     *  late (a busy UI thread) holds more movement, and the tilt is the same. After a rest the time counts from when the stick went back to its centre */
    static float[] swipe(float dx, float dy, long ms, float r, float sens) {
        float k = sens * SWIPE_FRAME_MS / (Math.max(SWIPE_MIN_MS, Math.min(ms, SWIPE_REST_MS)) * SWIPE_SCALE * r), sx = dx * k, sy = -dy * k, m = (float) Math.hypot(sx, sy);
        return m > 1 ? new float[] {sx / m, sy / m} : new float[] {sx, sy};
    }

    /** Time-aware EMA smoothing for Swipe velocity: suppresses 120Hz zero-delta stutter while snapping quickly on direction reversal */
    static float[] swipeSmooth(float rawX, float rawY, float prevX, float prevY, long dtMs) {
        float dt = Math.max(1f, Math.min(100f, dtMs));
        float alpha = 1f - (float) Math.exp(-dt / SWIPE_TAU_MS);
        if (rawX * prevX + rawY * prevY < 0) alpha = Math.max(alpha, 0.85f);
        return new float[] {prevX + alpha * (rawX - prevX), prevY + alpha * (rawY - prevY)};
    }

    /** Radial anti-deadzone + optional concave curve: clears game software deadzones (e.g. Zelda BotW ~18%) without adding rest drift */
    static float[] applyAntiDeadzone(float sx, float sy, float antiDz, float curve) {
        float m = (float) Math.hypot(sx, sy);
        if (m <= SWIPE_EPS) return new float[2];
        float t = Math.min(1f, m);
        float c = curve > 0 && curve != 1f ? (float) Math.pow(t, curve) : t;
        float dz = Math.max(0f, Math.min(0.45f, antiDz));
        float out = Math.min(1f, dz + (1f - dz) * c);
        return new float[] {sx / m * out, sy / m * out};
    }

    /** Dynamic follow (leash) for Floating/Hidden left stick: when the thumb drags past leashR (full tilt), slide the virtual anchor along behind it so reversing direction responds immediately without sticky over-travel */
    static float[] followAnchor(float ax, float ay, float x, float y, float leashR) {
        if (leashR <= 0) return new float[] {ax, ay};
        float dx = x - ax, dy = y - ay, d = (float) Math.hypot(dx, dy);
        if (d <= leashR) return new float[] {ax, ay};
        float k = leashR / d;
        return new float[] {x - dx * k, y - dy * k};
    }

    static int settle(float dx, float dy, long ms, boolean up, float slop, long tapMs) {
        if (Math.hypot(dx, dy) > slop) return FLOAT;
        return !up ? WAIT : ms <= tapMs ? TAP : NONE;
    }
}
