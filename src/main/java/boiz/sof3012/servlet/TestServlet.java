package boiz.sof3012.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet({
        "/account/sign-up", "/account/change-password", "/account/edit-profile", // Account
        "/video/list", "/video/detail/*", "/video/like/*", "/video/share/*",     // Video
        "/admin/video", "/admin/user", "/admin/like", "/admin/share"             // Admin
})
public class TestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        req.setAttribute("message", "Bạn đang truy cập vào: "+uri);
        req.getRequestDispatcher("/pages/page.jsp").forward(req, resp);

    }
}
