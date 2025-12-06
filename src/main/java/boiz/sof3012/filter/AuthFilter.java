package boiz.sof3012.filter;

import boiz.sof3012.models.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter({
        "/admin/*",                 // Admin bắt buộc
        "/account/change-password", // Cần login
        "/account/edit-profile",    // Cần login
        "/video/like/*",            // Cần login
        "/video/share/*"            // Cần login
})
public class AuthFilter implements Filter {

    public static final String SECURITY_URI = "securityUri"; // [cite: 496]

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();

        // Lấy User từ session
        User user = (User) session.getAttribute("user");
        String uri = req.getRequestURI();

        // LOGIC PHÂN QUYỀN
        // 1. Nếu chưa đăng nhập (user == null) -> Chặn tất cả URL trong danh sách Filter
        // 2. Nếu đã đăng nhập nhưng truy cập Admin mà không phải admin -> Chặn
        boolean error = false;
        String message = "";

        if (user == null) {
            error = true;
            message = "Vui lòng đăng nhập để sử dụng chức năng này!";
        } else if (uri.contains("/admin/") && !user.getAdmin()) {
            error = true;
            message = "Bạn không có quyền truy cập trang Admin!";
        }

        if (error) {
            // Lưu lại trang người dùng muốn vào để sau khi login xong chuyển hướng lại đó
            session.setAttribute(SECURITY_URI, uri);
            // Có thể thêm message vào session để hiển thị bên trang login
            session.setAttribute("message", message);

            // Chuyển hướng sang trang Login
            resp.sendRedirect(req.getContextPath() + "/login");
        } else {
            // Cho phép đi tiếp
            chain.doFilter(request, response);
        }
    }
}