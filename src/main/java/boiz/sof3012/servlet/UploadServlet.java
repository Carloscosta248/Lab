package boiz.sof3012.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;

@WebServlet("/api/upload")
@MultipartConfig() // Bắt buộc có để nhận file upload [cite: 566]
public class UploadServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("utf-8");

        try {
            // 1. Lấy file từ request
            Part part = req.getPart("file");

            // 2. Lưu file vào thư mục /uploads của dự án
            String uploadPath = req.getServletContext().getRealPath("/uploads");
            File dir = new File(uploadPath);
            if (!dir.exists()) dir.mkdirs(); // Tạo thư mục nếu chưa có

            String fileName = part.getSubmittedFileName();
            part.write(uploadPath + File.separator + fileName); // Lưu file

            // 3. Trả về JSON thông tin file [cite: 569-577]
            String json = String.format(
                    "{\"name\": \"%s\", \"type\": \"%s\", \"size\": %d}",
                    fileName, part.getContentType(), part.getSize()
            );
            resp.getWriter().print(json);

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().print("{\"error\": \"Lỗi upload file\"}");
        }
    }
}