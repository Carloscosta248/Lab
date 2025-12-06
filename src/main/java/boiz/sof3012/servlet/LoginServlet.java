package boiz.sof3012.servlet;

import boiz.sof3012.dao.UserDAO;
import boiz.sof3012.dao.impl.UserDAOImpl;
import boiz.sof3012.filter.AuthFilter;
import boiz.sof3012.models.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if("logout".equals(action)) {
            req.getSession().invalidate(); // Đăng xuất
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // Lấy message từ session (do AuthFilter gửi sang) nếu có
        String message = (String) req.getSession().getAttribute("message");
        if(message != null) {
            req.setAttribute("message", message);
            req.getSession().removeAttribute("message"); // Xóa sau khi đã lấy
        }

        req.getRequestDispatcher("/pages/lab4/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idOrEmail = req.getParameter("id");
        String password = req.getParameter("password");
        UserDAO dao = new UserDAOImpl();

        User user = dao.findByIdOrEmail(idOrEmail);

        if (user == null) {
            req.setAttribute("message", "Tài khoản không tồn tại!");
        } else if (!user.getPassword().equals(password)) {
            req.setAttribute("message", "Sai mật khẩu!");
        } else {
            // Đăng nhập thành công
            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            session.setAttribute("message", "Đăng nhập thành công!"); // Để hiển thị

            // KIỂM TRA TRANG CŨ CẦN QUAY LẠI [cite: 556]
            String securityUri = (String) session.getAttribute(AuthFilter.SECURITY_URI);

            if (securityUri != null) {
                // Nếu có trang cũ, xóa khỏi session và chuyển hướng tới đó
                session.removeAttribute(AuthFilter.SECURITY_URI);
                resp.sendRedirect(securityUri);
            } else {
                // Nếu không có, về trang chủ mặc định
                resp.sendRedirect(req.getContextPath() + "/video/list");
            }
            return; // Dừng hàm
        }
        req.getRequestDispatcher("/pages/lab4/login.jsp").forward(req, resp);
    }
}