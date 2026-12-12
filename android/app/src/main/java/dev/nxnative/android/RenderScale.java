package dev.nxnative.android;
// Native 3D render scale (DM_RENDER_SCALE, loader.c): for packs whose main.fixups.tsv includes "# RENDER_SCALE 1" (e.g. Breath of the Wild, Tears of the Kingdom),
// scales only the 3D scene buffers while keeping the 2D HUD, fonts and output sharp at full Docked 1080p without DM_RES_SCALE mix/scale-up overhead.

import android.content.Context;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

final class RenderScale {
    private RenderScale() {}

    static final String KEY = "render_scale_3d";
    private static final String[] VALUE = {"1.0", "0.90", "0.85", "0.80", "0.75", "0.65", "0.50"};
    private static final String[] SHORT = {"1.0x", "0.90x", "0.85x", "0.80x", "0.75x", "0.65x", "0.50x"};
    private static final String[] NAMES = {
            "1.0x (game's own / dynamic)",
            "0.90x (sharpest 3D, full HUD)",
            "0.85x (crisp 3D, full HUD)",
            "0.80x (balanced 3D, full HUD)",
            "0.75x (lighter 3D, full HUD)",
            "0.65x (light 3D, full HUD)",
            "0.50x (lightest 3D, full HUD)"
    };
    static final String NOTE = "Scales only the 3D scene while keeping menus, text and HUD sharp at full output size. Leave Resolution scale at 1x when using this. From the next start.";

    static boolean supported(File packDir) {
        if (packDir == null || !packDir.isDirectory()) return false;
        File f = new File(packDir, "main.fixups.tsv");
        if (!f.isFile()) return false;
        try {
            for (String line : Files.readAllLines(f.toPath(), StandardCharsets.UTF_8)) {
                String t = line.trim();
                if (t.startsWith("# RENDER_SCALE") && t.endsWith("1")) return true;
            }
        } catch (IOException | RuntimeException ignored) {}
        return false;
    }

    private static int index(String v) {
        if (v != null) {
            for (int i = 0; i < VALUE.length; i++) if (VALUE[i].equals(v)) return i;
        }
        return 0;
    }

    static String value(Context c, String id) {
        return VALUE[index(Prefs.of(c).getString(Prefs.gameKey(KEY, id), VALUE[0]))];
    }

    static void set(Context c, String id, String v) {
        if (v == null || VALUE[0].equals(v)) Prefs.of(c).edit().remove(Prefs.gameKey(KEY, id)).commit();
        else Prefs.of(c).edit().putString(Prefs.gameKey(KEY, id), v).commit();
    }

    /** Emit DM_RENDER_SCALE only when the pack has the native render-scale stub and the player picked below 1.0x */
    static void env(Context c, String id, File packDir, List<String> env) {
        if (!supported(packDir)) return;
        String v = value(c, id);
        if (!VALUE[0].equals(v)) env.add("DM_RENDER_SCALE=" + v);
    }

    /** Per-game row in Picture (shown only for packs with # RENDER_SCALE 1) */
    static Ui.Setting row(MainActivity a, Game g, Runnable done) {
        File packDir = g.packDir != null ? new File(g.packDir) : null;
        if (!supported(packDir)) return null;
        String id = g.titleId;
        int cur = index(value(a, id));
        Ui.Setting s = new Ui.Setting(a, "🎬", "3D render scale", v -> {
            new dev.peanuts.ui.Sheet(a).setTitle("3D render scale · " + g.name)
                    .setSingleChoiceItems(NAMES, index(value(a, id)), (x, w) -> {
                        set(a, id, VALUE[w]);
                        x.dismiss();
                        done.run();
                    }).setNegativeButton("Cancel", null).show();
        }).value(SHORT[cur] + (cur == 0 ? " (default)" : "")).chevron(a);
        return s.note(NOTE);
    }
}
