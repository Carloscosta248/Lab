package boiz.sof3012.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/user")
public class UserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Thiết lập kiểu trả về là JSON
        resp.setContentType("application/json");
        resp.setCharacterEncoding("utf-8");

        // 2. Tạo chuỗi JSON cứng (theo đề bài Lab 7 trang 1)
        String json = "{\"manv\": \"TeoNV\", \"hoTen\": \"Nguyễn Văn Tèo\", \"gioiTinh\": true, \"luong\": 950.5}";

        // 3. Gửi về client
        resp.getWriter().print(json);
    }
}