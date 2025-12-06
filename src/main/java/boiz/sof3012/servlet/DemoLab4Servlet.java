package boiz.sof3012.servlet;

import boiz.sof3012.dao.UserDAO;
import boiz.sof3012.dao.VideoDAO;
import boiz.sof3012.dao.impl.UserDAOImpl;
import boiz.sof3012.dao.impl.VideoDAOImpl;
import boiz.sof3012.models.ReportDTO;
import boiz.sof3012.models.User;
import boiz.sof3012.models.Video;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet({"/lab4/login", "/lab4/video", "/lab4/report"})
public class DemoLab4Servlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if (path.contains("login")) {
            doLogin(req, resp);
        } else if (path.contains("video")) {
            doVideo(req, resp);
        } else if (path.contains("report")) {
            doReport(req, resp);
        }
    }

    // BÀI 2: LOGIN
    private void doLogin(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getMethod().equalsIgnoreCase("POST")) {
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
                req.setAttribute("message", "Đăng nhập thành công!");
                req.getSession().setAttribute("user", user);

                resp.sendRedirect(req.getContextPath() + "/lab4/video");
                return;
            }
        }

        // Nếu có 'return' ở trên, code sẽ không bao giờ chạy xuống dòng này khi đăng nhập thành công
        req.getRequestDispatcher("/pages/lab4/login.jsp").forward(req, resp);
    }

    // BÀI 3: TÌM KIẾM VIDEO
    private void doVideo(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        VideoDAO dao = new VideoDAOImpl();
        String keyword = req.getParameter("keyword");

        List<Video> list;
        if (keyword != null && !keyword.isEmpty()) {
            list = dao.findByKeyword(keyword); // Gọi hàm mới viết
        } else {
            list = dao.findAll();
        }

        req.setAttribute("videos", list);
        req.setAttribute("keyword", keyword); // Để giữ lại từ khóa trên ô input
        req.getRequestDispatcher("/pages/lab4/video.jsp").forward(req, resp);
    }

    // BÀI 4: BÁO CÁO
    private void doReport(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        VideoDAO dao = new VideoDAOImpl();
        List<ReportDTO> reports = dao.getShareReport(); // Gọi hàm mới viết

        req.setAttribute("reports", reports);
        req.getRequestDispatcher("/pages/lab4/report.jsp").forward(req, resp);
    }
}