package boiz.sof3012.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class RestIO {
    private static ObjectMapper mapper = new ObjectMapper();

    // Đọc JSON từ Client -> Java Object
    public static <T> T readObject(HttpServletRequest req, Class<T> clazz) throws IOException {
        return mapper.readValue(req.getReader(), clazz);
    }

    // Gửi Java Object -> JSON về Client
    public static void writeObject(HttpServletResponse resp, Object data) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("utf-8");
        mapper.writeValue(resp.getWriter(), data);
    }
}