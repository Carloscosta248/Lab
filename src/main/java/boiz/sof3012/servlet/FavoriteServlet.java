package boiz.sof3012.servlet;

import boiz.sof3012.dao.FavoriteDAO;
import boiz.sof3012.dao.impl.FavoriteDAOImpl;
import boiz.sof3012.models.Favorite;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jboss.weld.context.http.Http;

import java.io.IOException;
import java.util.List;


@WebServlet("/all-favorites") // Ánh xạ tới đường dẫn mới
public class FavoriteServlet extends HttpServlet {

    private final FavoriteDAO favoriteDAO = new FavoriteDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            // 1. Gọi FavoriteDAO để lấy TẤT CẢ bản ghi Favorite
            // Hướng dẫn: List<Favorite> favorites = FavoriteDAO.findAll();
            List<Favorite> favorites = favoriteDAO.findAll();

            // 2. Đặt danh sách vào Request Scope
            req.setAttribute("favorites", favorites);

            // 3. Chuyển tiếp đến trang JSP
            req.getRequestDispatcher("/pages/all-favorites.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("message", "Lỗi truy xuất dữ liệu: " + e.getMessage());
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String userId = req.getParameter("userId");
        FavoriteDAO dao = new FavoriteDAOImpl();
        List<Favorite> list = dao.findFavoritesByUserId(userId);

        req.setAttribute("favorites", list);
        req.getRequestDispatcher("/pages/all-favorites.jsp").forward(req, resp);

    }
}
