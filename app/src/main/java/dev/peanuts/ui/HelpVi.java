package dev.peanuts.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import dev.peanuts.app.R;
import dev.peanuts.ingame.Row;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Vietnamese explanations and inline [?] square badge button for Settings, GamePage, TouchPage,
 * ControllersActivity, and the 0.2.3 card-based in-game Quick Menu.
 */
public final class HelpVi {
    private static final String TAG = "peanuts_help_q";
    private static final Map<String, String> VI;

    private HelpVi() {}

    static {
        Map<String, String> m = new HashMap<>();
        // --- Graphics / Đồ họa ---
        m.put("GPU driver", "Trình điều khiển (driver) Vulkan dùng để chạy game: driver gốc của máy hoặc driver Turnip bạn tự cài. Có thể chọn riêng cho từng game.\n\nGợi ý: Trên Snapdragon/Adreno, dùng Turnip thường ổn định và ít lỗi hình hơn driver hệ thống.");
        m.put("Console mode", "Docked dựng hình như cắm TV (tối đa 1080p, chữ và giao diện sắc nét). Handheld dựng hình như màn hình cầm tay Switch (tối đa 720p, nhẹ hơn nhưng mờ hơn và bật cảm ứng màn hình Switch).\n\nGợi ý: Chọn Docked + giảm '3D render scale' xuống 0.75x–0.80x để vừa nét HUD vừa mát máy.");
        m.put("Resolution", "Độ phân giải đầu ra mà game vẽ (áp dụng cho game có tùy chọn riêng). Có hiệu lực từ lần mở game sau.\n\n• Tăng: hình ảnh, chi tiết vật thể và chữ sắc nét hơn, nhưng tải GPU cao hơn, tốn pin và máy nóng nhanh hơn.\n• Giảm: nhẹ GPU, giữ FPS ổn định và mát máy hơn, đổi lại hình ảnh kém sắc nét hơn.");
        m.put("Window", "Kích thước cửa sổ hiển thị tách riêng với khung cảnh 3D (dành cho người kiểm thử).\n\n• Tăng: giao diện/menu và hình xuất ra sắc nét hơn nhưng tốn thêm băng thông GPU.\n• Giảm: nhẹ GPU hơn nhưng toàn bộ hình ảnh và chữ sẽ mềm hơn.");
        m.put("3D scene", "Kích thước riêng của khung cảnh 3D bên trong cửa sổ game, vẫn giữ menu và chữ sắc nét. Có hiệu lực từ lần mở game sau.\n\n• Tăng: khung cảnh 3D sắc nét, ít răng cưa hơn nhưng tải GPU nặng và dễ tụt FPS ở cảnh đông.\n• Giảm: nhẹ GPU, tăng FPS và mát máy rõ rệt mà chữ/HUD vẫn nét; cảnh 3D sẽ mềm hơn.");
        m.put("Resolution scale", "Nhân/chia toàn bộ độ phân giải game (cả cảnh 3D lẫn chữ/HUD). Có hiệu lực từ lần mở game sau.\n\n• Tăng (trên 1x): toàn bộ hình ảnh và chữ sắc nét hơn nhưng tốn GPU rất mạnh, dễ nóng và tụt FPS.\n• Giảm (dưới 1x): nhẹ GPU và mát máy hơn nhưng chữ và giao diện HUD cũng mờ theo.\n\nGợi ý: Nên giữ 1x và dùng '3D render scale' nếu game hỗ trợ.");
        m.put("3D render scale", "Chỉ thu nhỏ riêng khung cảnh 3D trong khi vẫn giữ nguyên chữ, bản đồ nhỏ và giao diện sắc nét ở 100% độ phân giải (ví dụ Docked 1080p). Có hiệu lực từ lần mở game sau.\n\n• Tăng (gần 1.00x): cảnh 3D nét tối đa nhưng tải GPU, điện năng và nhiệt tăng nhanh.\n• Giảm (0.75x–0.80x hoặc thấp hơn): nhẹ GPU đáng kể, dễ giữ 60 FPS và mát máy trong khi HUD vẫn nét 100%; cảnh 3D mềm hơn một chút.\n\nGợi ý: 0.75x–0.80x là điểm ngọt tốt nhất.");
        m.put("Upscaler", "Thuật toán phóng to hình ảnh lên vừa màn hình. Bilinear nhẹ và mát nhất; FSR và SGSR có thêm làm nét nhưng tốn thêm một ít GPU. Đổi trực tiếp ngay trong game.");
        m.put("Motion clarity", "Mức độ giữ khung hình cũ của bộ phóng to theo thời gian (Steady ↔ Clear).\n\n• Tăng (về phía Clear): ít bóng mờ/kéo vệt hơn khi xoay camera nhanh, nhưng dễ lộ răng cưa nhấp nháy ở cỏ/hàng rào.\n• Giảm (về phía Steady): hình tĩnh ổn định và ít nhấp nháy hơn, nhưng có thể để lại bóng mờ nhẹ khi vật thể chuyển động nhanh.");
        m.put("Sharpness", "Độ sắc nét của bộ phóng to.\n\n• Tăng: chi tiết và đường viền nổi bật, sắc cạnh hơn; đặt quá cao sẽ làm viền bị gắt, quầng sáng (haloing) và nhiễu hạt.\n• Giảm: hình mềm mại, tự nhiên và ít gai viền hơn; đặt quá thấp có thể hơi mờ.");
        m.put("Temporal sharpness", "Độ sắc nét cho bộ phóng to theo thời gian.\n\n• Tăng: bù độ mềm của phóng to theo thời gian giúp hình sắc nét hơn; quá cao dễ lộ viền cứng và nhấp nháy khi xoay camera.\n• Giảm: hình êm mắt, ít gắt viền hơn nhưng bớt sắc cạnh.");
        m.put("FSR sharpness", "Độ sắc nét RCAS của FSR 1 (Off → Max).\n\n• Tăng (về phía Max): hình sắc và rõ chi tiết hơn; cao quá dễ bị gắt viền và nhiễu.\n• Giảm (về phía Soft / Off): hình dịu, tự nhiên hơn nhưng mềm hơn.\n\nGợi ý: Mức Default cho hình cân bằng nhất.");
        m.put("CRT filter", "Bộ lọc giả lập màn hình TV CRT cổ điển (đường quét ngang, tối góc, cong màn hình). Có thể bật/tắt trực tiếp trong Quick Menu.");
        m.put("Screen filter", "Bộ lọc hình ảnh giả lập màn hình CRT/đường quét cổ điển ngay trong game.");
        m.put("CRT filter on the bottom screen", "Áp dụng cùng bộ lọc CRT lên màn hình phụ (chỉ trên máy 2 màn hình, Android 13+).");
        m.put("Also on the bottom screen", "Áp dụng cùng bộ lọc màn hình lên trang phụ ở màn hình dưới.");
        m.put("Display", "Cách hiển thị khung hình lên màn hình:\n\n• Fit: giữ đúng tỉ lệ 16:9 gốc (có viền đen trên màn dài), đảm bảo cả hình ảnh lẫn menu, chữ, icon và bản đồ đều chuẩn tỉ lệ 1:1 không bị méo.\n• Fill: tràn kín toàn màn hình không viền đen (tự chọn cách phù hợp nhất theo game; với game hỗ trợ mở rộng khung hình cần mở lại game, lưu ý menu/chữ/icon 2D vẫn có thể bị kéo giãn theo màn hình nếu chưa cài mod UI ngoài).");
        m.put("Shape", "Cách căn khung hình ngay trong game:\n\n• Fit: 16:9 chuẩn gốc, không méo chữ/menu.\n• Fill: tràn kín toàn màn hình không viền đen (với game có hỗ trợ mở rộng tỉ lệ 3D cần dừng rồi mở lại game để áp dụng).");
        m.put("Aspect ratio", "Tỉ lệ khung hình (16:9 gốc, Screen shape theo màn máy, 21:9, 20:9, 16:10, 4:3, 10:9, 1:1).\n\nĐổi tỉ lệ khác 16:9 cần bấm Stop rồi mở lại game để áp dụng. Lưu ý: đa số game Switch vẽ menu, chữ, icon và bản đồ ở lớp 2D 16:9 cố định nên các thành phần 2D này vẫn bị kéo giãn theo tỉ lệ mới trừ khi cài thêm mod UI ngoài.");
        m.put("Dynamic resolution", "Cho phép game tự hạ độ phân giải 3D tạm thời khi cảnh quá nặng để giữ vững FPS.\n\n• Tăng (đặt ngưỡng % cao hơn hoặc tắt Off): giữ độ nét ổn định hơn nhưng dễ tụt FPS hơn ở cảnh đông hiệu ứng.\n• Giảm (cho phép hạ xuống % thấp hơn): dễ giữ vững FPS mượt ở cảnh nặng, đổi lại hình sẽ tạm thời mờ hơn lúc tải cao.");
        m.put("Frame rate cap", "Giới hạn FPS tối đa của game. Đổi trực tiếp ngay trong game.\n\n• Tăng (40–60 FPS): chuyển động và thao tác mượt, nhạy hơn; đổi lại tăng tải CPU/GPU, tốn pin và máy nóng nhanh hơn.\n• Giảm (30 FPS): máy mát rõ rệt, tiết kiệm pin và ổn định khung hình hơn; đổi lại chuyển động kém mượt hơn.");
        m.put("Limit", "Giới hạn tốc độ khung hình tối đa ngay trong game.\n\n• Kéo sang phải (40–60+ FPS): mượt và nhạy hơn nhưng ấm máy và tốn pin hơn.\n• Kéo sang trái (30 FPS): mát máy, tiết kiệm pin và ổn định nhịp khung hình hơn.");
        m.put("Let the game decide", "Để game tự quyết định mức FPS gốc của nó (Game owned) thay vì áp giới hạn khung hình từ bên ngoài.");
        m.put("Hold 60 fps", "Giữ game chạy ở mức 60 FPS ngay cả khi một khung hình bị trễ nhẹ, thay vì tụt đột ngột xuống 30 FPS.");
        m.put("Hold 60 fps: never drop to 30, no frame holds", "Giữ game bám 60 FPS ngay cả khi một khung hình bị trễ nhẹ, tránh tụt đột ngột về 30 FPS.");
        m.put("Full game speed", "Giữ tốc độ game bình thường khi FPS bị tụt. Nếu tắt, game sẽ chạy chậm (slow-motion) theo FPS như trên máy Switch gốc.");
        m.put("Full speed below 60 fps", "Giữ tốc độ game bình thường khi chạy dưới 60 FPS (ví dụ 30 hoặc 40 FPS), không bị chậm như quay chậm.");
        m.put("Full game speed at low frame rates", "Giữ tốc độ game bình thường kể cả khi FPS tụt xuống thấp (không bị chậm như quay chậm).");
        m.put("Frame generation", "Tạo thêm khung hình trung gian để tăng độ mượt (ví dụ 30→60 FPS), đổi lại tăng nhẹ độ trễ điều khiển và tốn thêm GPU.\n\n• ZeroFG: tích hợp sẵn trong ứng dụng, bật dùng ngay không cần tệp ngoài.\n• LSFG: dùng bộ Lossless Scaling từ tệp Lossless.dll của bạn.");
        m.put("Frame generation options", "Tùy chỉnh chi tiết cho tạo khung hình: mức FPS mục tiêu (Target), hệ số nhân khung hình (2x/3x/4x), độ chi tiết chuyển động (LSFG) và chọn tệp Lossless.dll.");
        m.put("Frame generation (LSFG)", "Bật/tắt tạo khung hình trung gian bằng Lossless Scaling (LSFG) để nhân đôi độ mượt (ví dụ 30→60 FPS). Cần tệp Lossless.dll.");
        m.put("Method", "Chọn công cụ tạo khung hình trung gian trực tiếp trong game:\n\n• Off: tắt, chỉ hiển thị khung hình thật của game.\n• ZeroFG: bộ tạo khung hình tích hợp sẵn, không cần Lossless.dll.\n• LSFG: dùng Lossless Scaling (cần chọn sẵn tệp Lossless.dll).");
        m.put("Target", "Mức FPS mục tiêu cho tạo khung hình (Adaptive) hoặc chế độ Fixed (nhân cố định 2x/3x/4x).\n\n• Tăng (90–120 FPS): mượt hơn trên màn tần số quét cao nhưng tốn GPU, nóng máy hơn và dễ có bóng mờ/artifact.\n• Giảm (60 FPS hoặc Fixed): nhẹ GPU, mát máy và hình ổn định hơn.");
        m.put("Target frame rate", "Mức FPS mục tiêu mà tạo khung hình cố gắng đạt tới (chế độ Adaptive).\n\n• Tăng (90–120 FPS): hình mượt hơn trên màn tần số quét cao nhưng tốn thêm GPU, nóng máy hơn và dễ xuất hiện lỗi bóng/biến dạng (artifact).\n• Giảm (60 FPS hoặc Fixed): nhẹ GPU, mát máy và hình ổn định, ít artifact hơn.");
        m.put("Frames shown", "Hệ số nhân khung hình ở chế độ Fixed (ví dụ 2x biến 30 FPS thành 60 FPS).\n\n• Tăng (3x–4x): thêm nhiều khung hình nhưng tăng độ trễ tay, nặng GPU và dễ méo hình khi xoay camera nhanh.\n• Giảm (2x): cân bằng nhất về độ mượt, độ trễ và độ nét.");
        m.put("Frames per game frame", "Hệ số nhân khung hình ở chế độ Fixed (ví dụ 2x biến 30 FPS thành 60 FPS).\n\n• Tăng (3x–4x): tạo nhiều khung trung gian hơn nhưng tăng độ trễ điều khiển, nặng GPU và dễ bị méo hình khi xoay camera nhanh.\n• Giảm (2x): cân bằng nhất — ít trễ tay, nhẹ GPU và ít lỗi hình hơn.");
        m.put("Motion detail", "Độ phân giải ước lượng chuyển động (Flow scale) của LSFG.\n\n• Cao (75%–100%): ít nhòe viền nhân vật/HUD nhưng rất nặng GPU và nhanh nóng máy.\n• Thấp (25%–50%): nhẹ GPU, mát máy và giữ FPS gốc ổn định hơn.");
        m.put("Motion estimation resolution (lower is faster)", "Độ phân giải tính toán chuyển động (Flow scale) của LSFG.\n\n• Tăng (75%–100%): dự đoán chuyển động chính xác, ít nhòe viền HUD/nhân vật hơn nhưng rất nặng GPU và nhanh nóng máy.\n• Giảm (25%–50%): nhẹ GPU, mát máy và giữ FPS gốc tốt hơn rõ rệt; quá thấp (25%) có thể làm nhòe nhẹ quanh nhân vật khi xoay nhanh.");
        m.put("Cool mode", "Chế độ làm mát cân bằng: bỏ vòng lặp chờ CPU, chỉ kích xung GPU khi khung hình nặng thật sự cần để giữ mượt 60 FPS, tự tiết kiệm điện ở cảnh nhẹ/30 FPS và chỉ hạ xung bảo vệ khi máy quá nhiệt nặng. Đổi trực tiếp trong Quick Menu.\n\nGợi ý: Nên luôn BẬT.");
        m.put("Cool mode (less heat & power)", "Chế độ làm mát cân bằng: bỏ vòng lặp chờ CPU, chỉ kích xung GPU khi khung hình nặng thật sự cần để giữ mượt 60 FPS, tự tiết kiệm điện ở cảnh nhẹ/30 FPS và chỉ hạ xung bảo vệ khi máy quá nhiệt nặng. Đổi trực tiếp trong Quick Menu.\n\nGợi ý: Nên luôn BẬT.");
        m.put("Use fast cores", "Ép các luồng nặng nhất của game tránh các nhân tiết kiệm điện, chạy trên nhân hiệu năng cao. Nhanh hơn một chút nhưng máy ấm hơn.");
        m.put("Learn shaders while playing", "Tự động ghi nhận các shader/hiệu ứng mới gặp trong lúc chơi để biên dịch trước cho lần mở game tiếp theo, giúp giảm khựng hình (stutter) và vật thể hiện chậm. Có thể bật/tắt riêng từng game trong thẻ Peanuts.");
        m.put("Overlay", "Hiển thị bảng thông số FPS, nhiệt độ, công suất, pin... đè lên màn hình game. Bấm vào để chọn các chỉ số muốn hiện.");
        m.put("Performance overlay", "Mức hiển thị bảng thông số hiệu năng đè lên màn hình game: Off (tắt), Minimal (FPS), Normal (thêm nhiệt/pin/công suất), Full (đầy đủ GPU/CPU/RAM) hoặc Custom (tự chọn từng dòng).");
        m.put("Lines", "Chọn bật/tắt từng chỉ số cụ thể hiển thị trên bảng thông số Overlay (dùng khi đặt chế độ Custom).");
        m.put("Style and position", "Chọn kiểu hiển thị bảng thông số (Pill, Table, Classic) và vị trí đặt trên màn hình.");

        // --- Game options ---
        m.put("Switch 2 Edition", "Chọn khởi chạy phiên bản Switch gốc hay bản Switch 2 Edition (cả hai dùng chung tệp save).");
        m.put("Full vegetation", "Hiển thị đầy đủ cỏ và tán lá, hoặc giảm bớt để nhẹ GPU hơn.");
        m.put("Hidden layers off", "Bỏ qua các lớp hình ảnh bị che khuất để tăng tốc độ. Tắt mục này nếu thấy bị mất chi tiết hình ảnh.");
        m.put("Link Play", "Chơi nối mạng nội bộ cùng với máy tính (PC) làm máy chủ.");
        m.put("Game language", "Ngôn ngữ hiển thị bên trong game. Mặc định sẽ theo ngôn ngữ điện thoại nếu game có hỗ trợ.");

        // --- Controls / Điều khiển ---
        m.put("Controllers", "Cấu hình tay cầm vật lý cho từng người chơi: gán nút, cần analog và độ rung.");
        m.put("On-screen controller", "Cài đặt nút cảm ứng trên màn hình: bố cục, khi nào hiện, kích thước, độ mờ, độ nhạy cần gạt và rung.");
        m.put("On-screen controls", "Tùy chỉnh nút cảm ứng ngay trong game: độ mờ, kích thước, độ nhạy cần gạt trái/phải và bố cục nút.");
        m.put("Controller layout", "Chọn bố cục nút cảm ứng dùng cho game này: bố cục chung của mọi game, bố cục riêng bạn tự chỉnh, hoặc bố cục cài sẵn đi kèm bộ kit (.pnk).");
        m.put("Controller: in-game panel", "Cách mở menu trong game bằng tay cầm: bấm nhanh mở Game Menu, giữ lâu mở Quick Menu. Bằng cảm ứng: vuốt từ mép trái (Game Menu) hoặc mép phải (Quick Menu).");
        m.put("Quick menu button", "Gán riêng một nút trên tay cầm để mở ngay Quick Menu trong game.");
        m.put("Player 1", "Chọn tay cầm nào đảm nhận Người chơi 1 (Automatic sẽ tự ưu tiên tay cầm gắn ngoài).");
        m.put("Rumble", "Cho phép rung tay cầm, hoặc rung điện thoại khi không kết nối tay cầm.");
        m.put("Rumble (the game's vibration)", "Bật/tắt phản hồi rung của game (rung tay cầm hoặc rung điện thoại).");
        m.put("Button mapping", "Đổi vị trí nút bấm tay cầm riêng cho game này.");
        m.put("Motion sensitivity", "Độ nhạy cảm biến con quay hồi chuyển (gyro) khi ngắm bắn.\n\n• Tăng: chỉ cần nghiêng nhẹ máy là tâm ngắm xoay nhanh và rộng hơn, nhưng dễ rung tay và khó ngắm điểm nhỏ.\n• Giảm: ngắm đầm tay và chính xác từng chút hơn, nhưng phải nghiêng máy nhiều hơn khi quay góc rộng.");
        m.put("Dead zone", "Vùng chết ở tâm cần analog của tay cầm vật lý (0%–40%).\n\n• Tăng: triệt tiêu lỗi trôi cần (stick drift) khi tay cầm không về đúng tâm; đặt quá cao sẽ làm cần phản hồi chậm lúc mới đẩy.\n• Giảm: cần nhạy ngay từ độ nghiêng nhỏ nhất; đặt quá thấp có thể khiến nhân vật/camera tự trôi.");
        m.put("Range", "Phạm vi đầu ra tối đa của cần analog tay cầm vật lý (70%–130%).\n\n• Tăng (trên 100%): đạt mức nghiêng tối đa sớm hơn (hữu ích nếu cần tay cầm cũ không đẩy hết biên), nhưng giảm khoảng tinh chỉnh ở mép ngoài.\n• Giảm (dưới 100%): cần dịu hơn nhưng có thể không đạt 100% tốc độ chạy/xoay tối đa của game.");
        m.put("amiibo", "Giả lập quét tượng amiibo trực tiếp trong ứng dụng mà không cần tượng thật. Có hiệu lực từ lần mở game sau.");
        m.put("amiibo pictures", "Tải ảnh minh họa amiibo từ GitHub (AmiiboAPI) và lưu trên máy.");

        // --- Quick Menu Detailed Controls & TouchPage ---
        m.put("Show", "Khi nào hiển thị nút cảm ứng trên màn hình: Auto (tự ẩn khi dùng tay cầm vật lý), On (luôn hiện kể cả khi dùng tay cầm), Off (tắt hẳn, mọi chạm đều đi vào màn hình cảm ứng của game).");
        m.put("Hide after no touch", "Tự động ẩn nút cảm ứng nếu bạn không chạm màn hình trong một khoảng thời gian (chạm lại bất kỳ để hiện).\n\n• Tăng (hoặc chọn Off): nút cảm ứng giữ hiển thị lâu hơn (Off là luôn hiện), đỡ phải chạm đánh thức lại.\n• Giảm (số giây ngắn): màn hình thoáng nhanh hơn khi xem cắt cảnh hoặc ít chạm.");
        m.put("Show / hide button", "Hiện nút biểu tượng nhỏ ở giữa mép trên màn hình để bật/tắt nhanh nút cảm ứng (giữ lâu nút này để mở Quick Menu).");
        m.put("Fit to screen", "Tự động thu nhỏ tỷ lệ nút cảm ứng trên màn hình có chiều cao thấp để các nút không bị chồng lên nhau.");
        m.put("Spacing and offset", "Điều chỉnh khoảng cách giữa các cụm nút và dịch vị trí tổng thể (riêng cho màn ngang và màn dọc).\n\n• Tăng (Wider / dịch phải-dưới): giãn các nút xa nhau hơn để đỡ bấm nhầm hoặc dịch cụm nút sát mép thoải mái hơn.\n• Giảm (Closer / dịch trái-trên): gom các nút gần nhau hơn cho ngón tay dễ với tới.");
        m.put("Colors", "Chọn bộ màu sắc hoặc giao diện riêng cho các nút cảm ứng trên màn hình.");
        m.put("Vibrate on press", "Rung nhẹ phản hồi mỗi khi bạn chạm bấm nút cảm ứng trên màn hình.");
        m.put("Vibration", "Kiểu phản hồi rung (haptic) khi chạm nút cảm ứng trên màn hình (tắt, chạm nhẹ, bấm nút cơ hoặc kiểu máy chơi game).");
        m.put("Vibration strength", "Cường độ rung phản hồi khi chạm nút cảm ứng trên màn hình.\n\n• Tăng: cảm giác bấm rõ tay hơn nhưng tốn thêm một ít pin.\n• Giảm: rung êm và nhẹ nhàng hơn.");
        m.put("Invert right stick up / down", "Đảo ngược hướng lên/xuống của cần gạt phải (vuốt lên nhìn xuống, vuốt xuống nhìn lên — kiểu điều khiển máy bay/camera đảo).");
        m.put("Invert right stick left / right", "Đảo ngược hướng trái/phải của cần gạt phải khi xoay camera.");
        m.put("Snap to grid", "Tự động hít tâm nút vào đường lưới khi kéo thả trong trình chỉnh bố cục, giúp căn các nút thẳng hàng dễ hơn.");
        m.put("Grid size", "Kích thước mỗi ô lưới khi bật 'Snap to grid' trong trình chỉnh bố cục.\n\n• Tăng (dp lớn): các nút dễ thẳng hàng và đều nhau hơn nhưng ít vị trí trung gian để tinh chỉnh nhỏ.\n• Giảm (dp nhỏ): đặt nút tự do và sát vị trí mong muốn hơn nhưng khó căn đều bằng tay hơn.");
        m.put("Buttons shown", "Bật hoặc tắt hiển thị từng nút cảm ứng cụ thể trên màn hình.");
        m.put("Games with their own layout", "Xem hoặc đặt lại bố cục nút cảm ứng của những game đang dùng bố cục riêng.");
        m.put("Reset the controls", "Đưa kích thước, độ mờ, rung và khoảng cách nút cảm ứng về mặc định (vẫn giữ nguyên bố cục vị trí nút bạn đã chỉnh).");
        m.put("Use the settings for all games", "Xóa các cài đặt cảm ứng riêng của game này để dùng lại cài đặt chung (vẫn giữ nguyên bố cục nút riêng nếu có).");
        m.put("Left stick", "Kiểu hoạt động của cần gạt trái (di chuyển): Fixed (cố định), Float (hiện tại nơi chạm), Hidden (ẩn vòng tròn khi không chạm).");
        m.put("Left stick sensitivity", "Độ nhạy cần gạt trái (50%–250%, mặc định 150%).\n\n• Tăng: chỉ cần đẩy ngón tay một đoạn ngắn là nhân vật đã chạy hết tốc độ và đổi hướng nhanh; cao quá sẽ khó đi bộ chậm/lén lút.\n• Giảm: kiểm soát bước đi chậm và góc chạy chính xác hơn nhưng phải kéo ngón tay xa hơn mới chạy hết tốc.");
        m.put("Left stick anti-deadzone", "Bù vùng chết (deadzone) của game cho cần gạt trái (0%–30%, mặc định 15%).\n\n• Tăng: nhân vật phản hồi tức thì ngay khi vừa nhích nhẹ ngón tay; cao quá dễ khiến nhân vật bị nhảy vọt khi chạm nhẹ.\n• Giảm: khởi đầu di chuyển êm hơn nhưng nếu quá thấp có thể cảm thấy hơi trơ lúc mới đẩy.");
        m.put("Left stick follow (leash)", "Cho phép tâm cần gạt trái trượt nhẹ theo ngón tay khi kéo ra ngoài rìa ở chế độ Floating/Hidden, giúp đổi hướng ngược lại tức thì và không bị khựng.");
        m.put("Right stick", "Kiểu hoạt động của cần gạt phải (xoay camera): chọn Swipe để vuốt màn hình như Genshin/FPS, hoặc Hidden để ẩn hoàn toàn vòng tròn kể cả khi đang xoay camera (nhẹ GPU nhất).");
        m.put("Swipe sensitivity", "Tốc độ xoay camera khi vuốt nửa màn hình bên phải ở chế độ Swipe (25%–300%).\n\n• Tăng: vuốt quãng ngắn xoay được góc lớn hơn, quay đầu phản xạ nhanh hơn; cao quá dễ bị lố tay khi ngắm cung/nhìn gần.\n• Giảm: điều khiển góc nhìn mịn và chính xác hơn nhưng cần vuốt dài hơn để quay 180°.");
        m.put("Camera anti-deadzone", "Bù vùng chết camera của game cho cần phải / chế độ Swipe (0%–35%, mặc định 18%).\n\n• Tăng: camera nhích mượt ngay từ chuyển động ngón tay siêu nhỏ (hết trơ lúc mới chạm); cao quá camera có thể hơi giật khi rê thật chậm.\n• Giảm: rê chậm êm tay hơn nhưng dễ bị trơ một đoạn nhỏ đầu tiên do vùng chết gốc của game.");
        m.put("Right stick sensitivity", "Độ nhạy cần gạt phải ở chế độ cần analog thông thường Fixed / Float / Hidden (50%–250%).\n\n• Tăng: xoay camera nhanh hơn với quãng kéo ngón ngắn hơn; cao quá dễ xoay lố mục tiêu khi ngắm.\n• Giảm: xoay chậm, đầm tay và dễ căn ngắm chính xác hơn nhưng quay đầu chậm hơn.");
        m.put("Touch beside the buttons", "Cho phép chạm ở khoảng trống bên cạnh các nút cảm ứng để gửi vào màn hình cảm ứng của game (tắt đi giúp nhận cần gạt trái/phải tức thì không bị trễ slop).");
        m.put("Edit layout", "Mở trình kéo thả để tự di chuyển vị trí, chỉnh kích thước và gán nút giữ/turbo/macro cho từng nút cảm ứng trên màn hình.");
        m.put("Show the log over the game", "Hiện/ẩn dòng nhật ký kỹ thuật chạy trực tiếp trên màn hình game (chỉ nên bật khi cần kiểm tra lỗi).");
        m.put("Log over the game", "Hiện/ẩn các dòng nhật ký kỹ thuật mới nhất trực tiếp đè lên hình game (chỉ nên bật khi cần kiểm tra lỗi).");
        m.put("Show the overlay over the game", "Bật hoặc tắt bảng hiển thị thông số (FPS, nhiệt độ, công suất, pin...) đè lên góc màn hình khi đang chơi.");
        m.put("Style", "Kiểu giao diện của bảng thông số: Pill (viên thuốc gọn 1 dòng), Table (bảng chi tiết), Classic (kiểu cổ điển có biểu đồ khung hình).");
        m.put("Preset", "Mức độ chi tiết của bảng thông số Overlay: Minimal (gọn nhất, chỉ FPS) → Normal (thêm nhiệt/pin/công suất) → Full (đầy đủ cả GPU/CPU/RAM) → Custom (tự chọn từng mục).");
        m.put("Position", "Vị trí đặt khung hình game (Trên / Giữa / Dưới) hoặc bảng thông số trên màn hình.");
        m.put("Position (this screen)", "Vị trí khung hình game trên màn hình điện thoại (Trên / Giữa / Dưới).");
        m.put("With bottom stats", "Khi màn hình phụ đang hiện trang thống kê: Hide sẽ tự ẩn Overlay trên màn hình chính cho thoáng, Show vẫn giữ cả hai.");
        m.put("Items", "Chọn bật/tắt từng chỉ số cụ thể sẽ hiện trên bảng thông số Overlay (chỉ áp dụng khi Preset là Custom).");
        m.put("Picture", "Cách hiển thị khung hình trong game:\n\n• Fit: trả về 16:9 chuẩn gốc (không méo chữ, menu, icon, bản đồ).\n• Fill: tràn kín toàn màn hình không viền đen.\n\nBạn có thể chỉnh thêm kích thước (Size) và vị trí (Position) trực tiếp ngay trong game.");
        m.put("Size", "Chỉnh kích thước hiển thị (khung hình game, bảng thông số Overlay, nút cảm ứng hoặc độ rộng Quick Menu).\n\n• Tăng: to hơn, dễ nhìn và dễ bấm trúng hơn, nhưng chiếm nhiều diện tích màn hình hơn.\n• Giảm: gọn gàng, thoáng khung cảnh và giảm bấm nhầm nút sát nhau, nhưng chữ/nút nhỏ hơn.");
        m.put("Text", "Cỡ chữ bên trong thanh Quick Menu (Small / Normal / Large).\n\n• Tăng: chữ to, rõ và dễ đọc hơn nhưng mỗi trang chứa ít dòng hơn.\n• Giảm: hiển thị được nhiều mục hơn trên cùng một màn hình.");
        m.put("Text size", "Cỡ chữ bên trong thanh Quick Menu (Small / Normal / Large).\n\n• Tăng: chữ to, rõ và dễ đọc hơn nhưng mỗi trang chứa được ít dòng hơn (cần cuộn nhiều hơn).\n• Giảm: hiển thị được nhiều mục trên cùng một màn hình hơn nhưng chữ nhỏ hơn.");
        m.put("Layout", "Kiểu hiển thị và bố trí của menu trong game (thanh trượt bên cạnh hoặc bố cục gọn).");
        m.put("Vibrate on each step", "Rung phản hồi nhẹ mỗi khi bạn di chuyển hoặc chuyển mục trong menu trong game.");
        m.put("Menu sounds", "Phát âm thanh nhẹ mỗi khi di chuyển và chọn mục trong menu trong game.");
        m.put("Reduced motion", "Giảm các hiệu ứng chuyển động của giao diện, chỉ giữ hiệu ứng mờ dần nhẹ nhàng.");
        m.put("Start paused", "Tự động tạm dừng game mỗi khi bạn chuyển từ ứng dụng khác quay lại.");
        m.put("Opacity", "Độ đậm/mờ của các nút cảm ứng trên màn hình (10%–100%).\n\n• Tăng: nút và ký hiệu nổi rõ, dễ nhìn ngoài trời sáng nhưng che khuất khung cảnh game nhiều hơn.\n• Giảm: khung cảnh game thoáng và rõ hơn nhưng khó định vị nút nếu chưa quen tay.");
        m.put("Panel", "Chỉnh độ rộng (Size) và cỡ chữ (Text size) của thanh Quick Menu.\n\n• Tăng: bảng menu rộng, chữ và nút dễ bấm hơn nhưng che nhiều màn hình game hơn.\n• Giảm: thanh menu gọn hơn, đỡ che khung cảnh game.");
        m.put("Next start", "Các tùy chọn chỉ có hiệu lực ở lần khởi động game tiếp theo.");
        m.put("Pause when the game comes back from the background", "Tự động tạm dừng game mỗi khi bạn chuyển từ ứng dụng khác quay lại.");

        // --- Quick Menu: Peanuts tab (0.2.3) ---
        m.put("Battery target", "Chế độ cân bằng giữa độ mượt FPS và thời lượng pin (Battery / Balanced / Max), áp dụng trực tiếp lên giới hạn FPS của game này.\n\n• Tăng (về phía Max): ưu tiên FPS cao và mượt nhất (tối đa 60 FPS), đánh đổi máy ấm hơn và hao pin nhanh hơn.\n• Giảm (về phía Balanced / Battery): hạ giới hạn FPS (30 FPS hoặc thấp hơn) để máy mát và chơi lâu hơn nhiều.");
        m.put("Aim", "Chọn nhanh mục tiêu cân bằng pin và độ mượt (Battery / Balanced / Max), tự động chỉnh giới hạn FPS cho game này.");
        m.put("Play for", "Mục tiêu thời lượng chơi muốn pin trụ được cho phiên này (No goal, 30 phút → 5 giờ).\n\n• Tăng (đặt thời gian chơi dài hơn): ứng dụng sẽ tự động hạ giới hạn FPS thấp hơn (kiểm tra mỗi 30 giây) để kéo dài pin đủ tới mục tiêu.\n• Giảm (hoặc chọn No goal): cho phép giữ FPS cao và mượt hơn nhưng pin sẽ tụt nhanh hơn.");
        m.put("Save guard", "Tự động tạo bản sao lưu dự phòng mỗi khi game ghi tệp save trong phiên chơi (giữ tối đa 10 bản gần nhất để khôi phục khi cần).");
        m.put("Save timeline", "Tự động sao lưu mỗi khi game ghi save kèm ảnh chụp màn hình lúc lưu, tạo thành dòng thời gian giúp bạn quay lại bất kỳ mốc nào trước đó.");
        m.put("Go back to a save", "Mở danh sách các mốc save đã sao lưu kèm ảnh chụp màn hình; chọn một mốc sẽ khởi chạy lại game từ đúng thời điểm đó.");
        m.put("Take a picture", "Chụp ảnh màn hình khung hình game sạch (không dính menu) và lưu vào thư mục Pictures/Peanuts.");
        m.put("Write a note for next time", "Viết ghi chú cá nhân cho game này (ví dụ đang làm nhiệm vụ nào, cần đi đâu tiếp) để hiện lại ở lần mở game sau.");
        m.put("Shows", "Chọn nội dung hiển thị trên màn hình phụ khi game không có companion: Stats (thống kê), Cover (ảnh bìa) hoặc Off (tắt đen để tiết kiệm pin).");
        m.put("Smoother next start", "Tự động ghi nhận các shader mới gặp khi chơi để biên dịch trước cho lần mở game tiếp theo, giúp giảm khựng hình (stutter).");
        m.put("Session report", "Biểu đồ FPS, công suất tiêu thụ và nhiệt độ đỉnh của phiên chơi hiện tại; hỗ trợ xuất tệp JSON (Export), ảnh thẻ phiên chơi (Session card) hoặc chia sẻ văn bản.");

        // --- Companion & Screens ---
        m.put("Companion", "Cài đặt, cập nhật hoặc gỡ trang phụ (bản đồ, túi đồ, thống kê) làm riêng cho game này.");
        m.put("Companions", "Quản lý các trang phụ (companion) hiển thị song song khi chơi game trên màn hình phụ, cạnh khung hình hoặc trên TV; hỗ trợ cài từ tệp .dsmod.zip ngoại tuyến.");
        m.put("Show the companion", "Chọn hiển thị trang phụ của game trên màn hình thứ hai, TV hoặc cạnh khung hình game trong lúc chơi.");
        m.put("Arrange screens", "Kéo thả để đặt vị trí khung hình game (và trang phụ nếu có) ở nơi bạn muốn trên màn hình.");
        m.put("Dual-screen companion", "Cài đặt, cập nhật hoặc gỡ trang phụ (bản đồ, túi đồ, thống kê) làm riêng cho game này.");
        m.put("Install from file", "Cài đặt trang phụ (companion) cho game từ tệp .dsmod.zip có sẵn trên máy.");
        m.put("Second screen", "Bật/tắt hiển thị trang phụ của game trên màn hình thứ hai trong lúc chơi.");
        m.put("Bottom screen", "Bật/tắt hiển thị ứng dụng trên màn hình phụ (chỉ dành cho máy 2 màn hình).");
        m.put("Games without a companion", "Chọn nội dung hiển thị trên màn hình phụ khi game không có companion (thống kê, ảnh bìa hoặc màn hình Android).");
        m.put("Swap screens", "Đảo vị trí màn hình chính và màn hình phụ.");
        m.put("Match main screen brightness", "Đồng bộ độ sáng màn hình phụ theo màn hình chính.");
        m.put("Dual-screen companions", "Quản lý trang phụ hiển thị bản đồ/túi đồ/thống kê song song khi chơi game.");
        m.put("Companion beside the game", "Chia đôi màn hình để hiện trang phụ cạnh game khi dùng tay cầm trên máy 1 màn hình.");
        m.put("Companion on a TV", "Hiển thị trang phụ lên TV/màn hình ngoài khi kết nối.");
        m.put("TV and monitors", "Chọn chế độ xuất hình ra TV hoặc màn hình ngoài.");
        m.put("Screen rotation", "Chọn hướng xoay màn hình khi chơi: ngang tự đảo 2 bên (Landscape), khóa cứng 1 bên (Landscape fixed / Reverse landscape fixed — tiện khi cắm tay cầm/sạc 1 bên), hoặc tự xoay theo điện thoại (Automatic).");
        m.put("Keep the screen on while preparing", "Giữ sáng màn hình trong lúc chuẩn bị/build game để hệ điều hành không dừng tiến trình.");

        // --- Library / Thư viện ---
        m.put("Game folder", "Thư mục chứa tệp game (NSP, NSZ, XCI, XCZ, .nup...). Tất cả game trong đây sẽ hiện ở màn hình chính.");
        m.put("Update and DLC folder", "Thư mục chứa tệp bản cập nhật (Update) và DLC định dạng NSP/NSZ, tự động ghép theo mã game.");
        m.put("Build folder", "Thư mục lưu bản dựng (pack) của game trên bộ nhớ máy hoặc thẻ nhớ.");
        m.put("Frontend pictures", "Thư mục chứa ảnh bìa từ frontend (như ES-DE, Cocoon) để ứng dụng tự lấy hiển thị.");
        m.put("Frontend folder", "Thư mục xuất phím tắt khởi chạy game cho các ứng dụng frontend.");
        m.put("Add folder", "Thêm thư mục mới cho game, bản cập nhật/DLC, thư mục build hoặc frontend.");
        m.put("Folders", "Xem đường dẫn chứa tệp game, pack và tệp save của game.");
        m.put("Rescan", "Quét lại toàn bộ thư mục để cập nhật các game bạn vừa thêm hoặc xóa.");
        m.put("Load NSP / XCI directly", "Chạy trực tiếp tệp NSP/XCI không nén mà không cần tạo bản sao .nup (tiết kiệm nhiều GB bộ nhớ). Tệp gốc phải giữ nguyên vị trí.");
        m.put("Free up space", "Xóa tệp dump gốc của game đã build xong để giải phóng bộ nhớ (game vẫn chơi bình thường từ bản build).");
        m.put("Storage", "Quét và dọn dẹp các tệp rác/tệp cũ không còn dùng. Tuyệt đối không xóa tệp save.");
        m.put("Played", "Tổng thời gian bạn đã chơi game trong ứng dụng.");
        m.put("Only while charging", "Chỉ tự động bắt đầu build game mới khi điện thoại đang cắm sạc.");
        m.put("Overnight", "Chỉ tự động bắt đầu build game mới vào ban đêm (23:00 đến 7:00).");
        m.put("Ignore PCs", "Bỏ qua trạng thái đồng bộ từ công cụ build trên máy tính qua ADB.");

        // --- Console / Hệ thống ---
        m.put("Keys", "Tệp prod.keys của máy Switch dùng để đọc và dựng game.");
        m.put("Firmware", "Bộ firmware của máy Switch (cung cấp phông chữ và dữ liệu Mii). Nên cùng phiên bản với Keys.");
        m.put("Console language", "Ngôn ngữ hệ máy mặc định cho tất cả các game (Tiếng Anh, Tiếng Nhật, Tiếng Tây Ban Nha...). Khi đã chọn, mục Game language mặc định của từng game sẽ theo ngôn ngữ này thay vì ngôn ngữ điện thoại.");
        m.put("Time of day", "Đồng hồ hệ thống mà game nhìn thấy từ lần khởi chạy tiếp theo.");
        m.put("Saves folder", "Chọn một thư mục chung lưu toàn bộ save của các game (mỗi game nằm trong thư mục theo Title ID), giúp đồng bộ bằng Syncthing/chỉnh sửa save và giữ lại save ngay cả khi gỡ ứng dụng.");
        m.put("Skin", "Chọn bộ giao diện (skin) ảnh cho nút bấm, cần gạt và D-pad ảo (dùng chung cho mọi game hoặc đặt riêng cho từng game).");
        m.put("Editor background", "Chọn ảnh nền hiển thị phía sau khung chỉnh bố cục nút ảo (ảnh khung hình cuối của game gần nhất, ảnh tự chọn hoặc nền tối mặc định).");
        m.put("Export layout", "Xuất toàn bộ bố cục nút cảm ứng, màu sắc, cài đặt cảm ứng và skin đang dùng thành một tệp .pnc để sao lưu hoặc chia sẻ.");
        m.put("Import layout", "Nhập bố cục nút cảm ứng từ tệp .pnc, cấu hình/skin ARMSX2, overlay RetroArch hoặc gói skin (.zip).");

        // --- Saves / Dữ liệu lưu ---
        m.put("Back up saves", "Sao lưu tệp save hiện tại thành bản dự phòng an toàn.");
        m.put("Restore saves", "Khôi phục tệp save từ bản sao lưu trước đó (bản hiện tại sẽ được sao lưu trước).");
        m.put("Import save", "Nhập tệp save từ tệp .zip hoặc thư mục bên ngoài.");
        m.put("Copy to another user", "Chép tệp save sang tài khoản người chơi khác trên máy.");
        m.put("Delete save data", "Sao lưu dự phòng rồi xóa save hiện tại để chơi lại từ đầu.");

        // --- Build / Help / App / Account / Developer ---
        m.put("Prepare again", "Dựng lại pack của game từ tệp gốc (dùng khi vừa cập nhật bản vá hoặc game bị lỗi).");
        m.put("Preparing", "Quản lý tiến trình dựng game đang chạy.");
        m.put("Export pack…", "Xuất pack của game ra một tệp .zip để sao lưu hoặc chép sang máy khác.");
        m.put("Import pack…", "Nhập pack của game từ tệp .zip hoặc thư mục.");
        m.put("Add to home screen", "Tạo biểu tượng lối tắt mở nhanh game này ngoài màn hình chính điện thoại.");
        m.put("Share log", "Chia sẻ tệp nhật ký (log) mới nhất để kiểm tra lỗi hoặc tối ưu hiệu năng.");
        m.put("Share log…", "Chia sẻ tệp nhật ký (log) mới nhất của lần chơi hoặc lần build game.");
        m.put("Share build log", "Chia sẻ tệp nhật ký quá trình build game dưới dạng .zip.");
        m.put("Send log", "Gửi tệp nhật ký (log) gần nhất kèm thông tin cấu hình máy để hỗ trợ xử lý lỗi.");
        m.put("Try again", "Báo cáo lỗi trước đó của bạn đã được đánh dấu là đã sửa ở phiên bản này: mở game chơi thử rồi xác nhận Đã sửa hay Vẫn lỗi.");
        m.put("Report how it runs…", "Tạo báo cáo mức độ tương thích (máy, GPU, driver, phiên bản game) để chia sẻ cho cộng đồng.");
        m.put("peanuts-native.dev", "Liên kết tài khoản peanuts-native.dev để gửi báo cáo tương thích và theo dõi tiến độ sửa lỗi.");
        m.put("My reports", "Xem danh sách các báo cáo game bạn đã gửi lên peanuts-native.dev.");
        m.put("Report updates", "Nhận thông báo khi báo cáo lỗi bạn đã gửi có cập nhật hoặc đã được khắc phục.");
        m.put("Users", "Quản lý tài khoản người chơi (mỗi tài khoản có tệp save riêng).");
        m.put("Miis", "Tạo và quản lý nhân vật Mii.");
        m.put("Home view", "Chọn kiểu hiển thị danh sách game ở màn hình chính (Lưới, Hàng, Gọn, Băng chuyền...).");
        m.put("Haptics", "Phản hồi rung nhẹ khi chạm vào giao diện ứng dụng.");
        m.put("Theme", "Đổi giao diện màu sắc và hình nền của ứng dụng.");
        m.put("Motion", "Bật hoặc giảm hiệu ứng chuyển động của giao diện.");
        m.put("Sounds", "Âm thanh nhẹ khi bấm nút trong giao diện và menu.");
        m.put("Pop-ups", "Hiển thị thông báo nhỏ ngắn gọn trên màn hình.");
        m.put("Place in games", "Chọn vị trí hiện thông báo nhỏ khi đang chơi game.");
        m.put("Pop-up time", "Thời gian hiển thị của mỗi thông báo nhỏ.\n\n• Tăng: giữ thông báo lâu hơn để kịp đọc kỹ nhưng che góc màn hình lâu hơn.\n• Giảm: thông báo biến mất nhanh, gọn màn hình hơn nhưng dễ bỏ lỡ nếu không nhìn kịp.");
        m.put("Pop-up size", "Kích thước chữ của thông báo nhỏ.\n\n• Tăng: chữ thông báo to, dễ đọc hơn nhưng chiếm nhiều diện tích màn hình hơn.\n• Giảm: gọn gàng, đỡ vướng tầm nhìn khi đang chơi nhưng chữ nhỏ hơn.");
        m.put("Pop-ups at once", "Số lượng thông báo nhỏ hiển thị cùng lúc.\n\n• Tăng: xem được nhiều thông báo đồng thời không cần đợi nhưng tốn nhiều không gian màn hình hơn.\n• Giảm: màn hình thoáng hơn, các thông báo sau sẽ chờ hiện lần lượt.");
        m.put("Pop-up sound", "Phát âm thanh nhẹ khi có thông báo mới.");
        m.put("Mods tab", "Hiện thẻ Mods & Cheats trong Quick Menu khi đang chơi game.");
        m.put("App update", "Kiểm tra, tải và cài đặt phiên bản ứng dụng mới hơn.");
        m.put("Check for updates", "Kiểm tra bản cập nhật mới của ứng dụng trên GitHub.");
        m.put("Beta updates", "Nhận các bản thử nghiệm (beta) trước khi phát hành chính thức.");
        m.put("Changelog", "Xem danh sách thay đổi của phiên bản hiện tại.");
        m.put("Build kits", "Tải hoặc nhập gói cấu hình (.pnk Build kits) gồm bản vá, bố cục tay cầm và tối ưu shader cho từng game.");
        m.put("Mod kits", "Tải bộ chuyển đổi mod cho phiên bản game của bạn.");
        m.put("Smooth Experience", "Ẩn các dòng log kỹ thuật lúc vào game, thay bằng ảnh bìa gọn gàng.");
        m.put("Start screen", "Hiển thị ảnh bìa game thay cho dòng log kỹ thuật lúc khởi động.");
        m.put("Preparing graphics notice", "Ẩn thông báo biên dịch đồ họa nền để tránh rối mắt khi chơi.");
        m.put("Graphics driver notice", "Ẩn thông báo cảnh báo từ driver đồ họa.");
        m.put("Play with other apps' sound", "Cho phép nghe nhạc/xem video từ ứng dụng khác song song khi đang chơi game.");
        m.put("Readiness check", "Kiểm tra nhanh phần cứng, bộ nhớ, driver GPU và mức độ sẵn sàng của máy.");
        m.put("Graphics self-test", "Chạy bài kiểm tra đồ họa ngắn vài giây để kiểm tra driver GPU.");
        m.put("Questions and answers", "Mở trang hỏi đáp thường gặp trên trình duyệt.");
        m.put("GPU timing", "Cách đo thời gian GPU để hệ thống độ phân giải động hoạt động chính xác.");
        m.put("Instanced draws", "Gộp các vật thể lặp lại thành một lệnh vẽ để nhẹ GPU (chế độ thử nghiệm).");
        m.put("Classic render passes", "Dùng render pass kiểu cũ thay cho dynamic rendering để giảm tải CPU trên driver Qualcomm.");
        m.put("Background pipelines", "Biên dịch shader ở nền để tránh khựng hình (stutter) khi chơi lần đầu. Nên BẬT.");
        m.put("RAM saver", "Lưu bớt dữ liệu texture ra tệp thay vì giữ trong RAM (dành cho máy ít RAM).");
        m.put("Pause on return", "Tự động tạm dừng game khi bạn chuyển từ ứng dụng khác quay lại.");
        m.put("Advanced", "Toàn bộ công tắc kỹ thuật nâng cao của trình giả lập (mặc định là Auto).");
        m.put("Advanced switches", "Toàn bộ công tắc kỹ thuật nâng cao riêng cho game này.");
        m.put("Tester settings", "Hiện thêm các tùy chọn nâng cao dành cho người kiểm thử.");
        m.put("ADB control (debug)", "Cho phép điều khiển cài game/driver qua lệnh ADB từ máy tính.");
        m.put("Developer view", "Hiện thêm thông báo kỹ thuật dành cho lập trình viên.");
        m.put("Extra environment", "Thêm biến môi trường tùy chỉnh cho game (dành cho người kiểm thử).");
        VI = Collections.unmodifiableMap(m);
    }

    /** Vietnamese explanation for a setting row, supporting dynamic prefixes like "Opacity 50 %" or "Size 100 %". */
    public static String text(String title, boolean isGame) {
        if (title == null) return null;
        String k = title.trim();
        if (k.isEmpty()) return null;
        String vi = VI.get(k);
        if (vi != null) return vi;
        // Handle dynamic labels that include live numbers or values
        if (k.startsWith("Opacity ")) return VI.get("Opacity");
        if (k.startsWith("Size ")) return VI.get("Size");
        if (k.startsWith("Aspect ratio:")) return VI.get("Aspect ratio");
        if (k.startsWith("Dynamic resolution")) return VI.get("Dynamic resolution");
        if (k.startsWith("Motion sensitivity")) return VI.get("Motion sensitivity");
        if (k.startsWith("Motion clarity")) return VI.get("Motion clarity");
        if (k.startsWith("Temporal sharpness")) return VI.get("Temporal sharpness");
        if (k.startsWith("FSR sharpness")) return VI.get("FSR sharpness");
        if (k.startsWith("Sharpness")) return VI.get("Sharpness");
        if (k.startsWith("Frame generation")) return VI.get("Frame generation");
        if (k.startsWith("Left stick sensitivity")) return VI.get("Left stick sensitivity");
        if (k.startsWith("Left stick anti-deadzone")) return VI.get("Left stick anti-deadzone");
        if (k.startsWith("Right stick sensitivity")) return VI.get("Right stick sensitivity");
        if (k.startsWith("Swipe sensitivity")) return VI.get("Swipe sensitivity");
        if (k.startsWith("Camera anti-deadzone")) return VI.get("Camera anti-deadzone");
        if (k.startsWith("Play for ") || k.startsWith("Play for:")) return VI.get("Play for");
        if (k.startsWith("Dead zone ") || k.startsWith("Dead zone:")) return VI.get("Dead zone");
        if (k.startsWith("Range ") || k.startsWith("Range:")) return VI.get("Range");
        if (k.startsWith("Vibration strength")) return VI.get("Vibration strength");
        if (isGame) {
            String g = GameHelp.of(k);
            if (g != null && !g.isEmpty()) return g;
        }
        SettingsHelp.Help s = SettingsHelp.of(k);
        return s != null ? s.text : null;
    }

    private static TextView makeBadge(Activity a, String title, String full, boolean darkSurface, boolean compact) {
        int sz = PUi.dp(a, compact ? 22 : 26);
        TextView btn = new TextView(a);
        btn.setTag(TAG);
        btn.setText("?");
        btn.setTextSize(TypedValue.COMPLEX_UNIT_DIP, compact ? 11.5f : 13);
        btn.setTypeface(Typeface.DEFAULT_BOLD);
        btn.setGravity(Gravity.CENTER);
        btn.setIncludeFontPadding(false);
        btn.setPadding(0, 0, 0, 0);
        btn.setMinWidth(0);
        btn.setMinHeight(0);
        btn.setSingleLine(true);

        int fg;
        int bgCol;
        int strokeCol;
        if (darkSurface) {
            fg = 0xFFF2F2F2;
            bgCol = 0x24FFFFFF;
            strokeCol = 0x66FFFFFF;
        } else {
            int base = a.getColor(R.color.pn_text);
            int rgb = base & 0x00FFFFFF;
            fg = rgb | 0xE6000000;
            bgCol = rgb | 0x16000000;
            strokeCol = rgb | 0x55000000;
        }
        btn.setTextColor(fg);
        btn.setContentDescription("Giải thích " + title);
        btn.setFocusable(false);
        btn.setClickable(true);

        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(PUi.dp(a, compact ? 6 : 7));
        bg.setColor(bgCol);
        bg.setStroke(Math.max(1, PUi.dp(a, 1)), strokeCol);
        btn.setBackground(bg);

        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(sz, sz);
        lp.gravity = Gravity.CENTER_VERTICAL;
        int margin = PUi.dp(a, compact ? 4 : 6);
        lp.setMarginStart(margin);
        lp.setMarginEnd(compact ? PUi.dp(a, 2) : margin);
        btn.setLayoutParams(lp);

        btn.setOnClickListener(v -> {
            new AlertDialog.Builder(a)
                    .setTitle(title)
                    .setMessage(full)
                    .setPositiveButton("Đã hiểu", null)
                    .show();
        });
        return btn;
    }

    /** Attaches a crisp rounded-square [?] button to a horizontal setting row. Safe to call repeatedly. */
    public static void attach(Activity a, View row, String title, boolean isGame) {
        if (a == null || !(row instanceof LinearLayout) || title == null) return;
        LinearLayout ll = (LinearLayout) row;
        if (ll.getOrientation() != LinearLayout.HORIZONTAL) return;
        if (ll.findViewWithTag(TAG) != null) return;
        String body = text(title, isGame);
        if (body == null || body.isEmpty()) return;

        SettingsHelp.Help sh = !isGame ? SettingsHelp.of(title) : null;
        String deflt = sh != null ? sh.deflt : null;
        String full = deflt != null ? body + "\n\nMặc định: " + deflt : body;

        TextView btn = makeBadge(a, title, full, false, false);

        int n = ll.getChildCount();
        int idx = n;
        if (n > 0) {
            View last = ll.getChildAt(n - 1);
            if (last instanceof Switch || last instanceof ImageView || last.getClass().getSimpleName().contains("Switch")) {
                idx = n - 1;
            }
        }
        ll.addView(btn, idx);
    }

    /** Attaches a compact [?] badge inside a 0.2.3 card-based in-game Row right after its title column. */
    private static void attachCardRow(Activity a, Row row) {
        if (row.getChildCount() == 0) return;
        View first = row.getChildAt(0);
        if (!(first instanceof LinearLayout)) return;
        LinearLayout top = (LinearLayout) first;
        if (top.getOrientation() != LinearLayout.HORIZONTAL || top.findViewWithTag(TAG) != null) return;
        int wordsIdx = -1;
        String title = null;
        for (int j = 0; j < top.getChildCount(); j++) {
            View c = top.getChildAt(j);
            if (c instanceof LinearLayout && ((LinearLayout) c).getOrientation() == LinearLayout.VERTICAL) {
                LinearLayout words = (LinearLayout) c;
                if (words.getChildCount() > 0 && words.getChildAt(0) instanceof TextView) {
                    CharSequence cs = ((TextView) words.getChildAt(0)).getText();
                    title = cs == null ? "" : cs.toString().trim();
                    wordsIdx = j;
                    break;
                }
            }
        }
        if (wordsIdx < 0 || title == null || title.isEmpty()) return;
        String body = text(title, true);
        if (body == null || body.isEmpty()) return;
        top.addView(makeBadge(a, title, body, true, true), wordsIdx + 1);
    }

    /** Recursively attaches [?] badges to 0.2.3 in-game Row cards and legacy Quick Menu rows. */
    public static void attachQuickMenu(Activity a, ViewGroup root) {
        if (a == null || root == null) return;
        int n = root.getChildCount();
        for (int i = 0; i < n; i++) {
            View child = root.getChildAt(i);
            if (child.getVisibility() == View.GONE || TAG.equals(child.getTag())) continue;
            if (child instanceof Row) {
                attachCardRow(a, (Row) child);
                continue;
            }
            if (child instanceof LinearLayout) {
                LinearLayout ll = (LinearLayout) child;
                if (ll.getOrientation() == LinearLayout.HORIZONTAL) {
                    if (ll.findViewWithTag(TAG) == null) {
                        for (int j = 0; j < ll.getChildCount(); j++) {
                            View c = ll.getChildAt(j);
                            if (c.getVisibility() == View.GONE) continue;
                            if (c instanceof TextView && !(c instanceof Button)) {
                                String t = ((TextView) c).getText() == null ? "" : ((TextView) c).getText().toString().trim();
                                String body = text(t, true);
                                if (body != null && !body.isEmpty()) {
                                    TextView btn = makeBadge(a, t, body, true, true);
                                    int idx = ll.getChildCount();
                                    if (ll.getChildCount() > 0) {
                                        View last = ll.getChildAt(ll.getChildCount() - 1);
                                        if (last instanceof Switch || last instanceof ImageView || last.getClass().getSimpleName().contains("Switch")) {
                                            idx = ll.getChildCount() - 1;
                                        }
                                    }
                                    ll.addView(btn, idx);
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    attachQuickMenu(a, ll);
                }
            } else if (child instanceof ViewGroup) {
                attachQuickMenu(a, (ViewGroup) child);
            } else if (child instanceof TextView && root instanceof LinearLayout
                    && ((LinearLayout) root).getOrientation() == LinearLayout.VERTICAL) {
                // Skip card section headers inside Cards.TAG containers so badges live on rows, not uppercase headers
                if (dev.peanuts.ingame.Cards.TAG.equals(root.getTag())) continue;
                String t = ((TextView) child).getText() == null ? "" : ((TextView) child).getText().toString().trim();
                String body = text(t, true);
                if (body == null || body.isEmpty()) continue;
                ViewGroup.LayoutParams origLp = child.getLayoutParams();
                LinearLayout wrap = new LinearLayout(a);
                wrap.setOrientation(LinearLayout.HORIZONTAL);
                wrap.setGravity(Gravity.CENTER_VERTICAL);
                root.removeViewAt(i);
                LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
                wrap.addView(child, tlp);
                wrap.addView(makeBadge(a, t, body, true, true));
                root.addView(wrap, i, origLp);
            }
        }
    }
}
