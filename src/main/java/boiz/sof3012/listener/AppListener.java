package boiz.sof3012.listener; // Đổi package theo đúng project của bạn

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {

    // Đường dẫn tuyệt đối
    private final String COUNT_FILE = "D:/JavaBase/demo1/visitors.txt";

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext application = sce.getServletContext();
        Integer visitors = 0;
        try {
            Path path = Paths.get(COUNT_FILE);
            if (Files.exists(path)) {
                String content = Files.readString(path).trim();
                visitors = Integer.parseInt(content);
            }
        } catch (Exception e) {
            visitors = 0;
        }
        application.setAttribute("visitors", visitors);
        System.out.println("AppListener: Đã đọc số visitors ban đầu: " + visitors);
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        ServletContext application = se.getSession().getServletContext();

        // 1. Tăng số đếm
        Integer visitors = (Integer) application.getAttribute("visitors");
        if (visitors == null) visitors = 0; // Phòng trường hợp null
        visitors++;
        application.setAttribute("visitors", visitors);

        // 2. GHI FILE NGAY LẬP TỨC (Thay đổi quan trọng)
        // Không đợi đến contextDestroyed nữa
        try {
            Path path = Paths.get(COUNT_FILE);
            Files.writeString(path, String.valueOf(visitors),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("AppListener: Đã ghi file visitors.txt: " + visitors);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        // Không làm gì
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Không cần ghi ở đây nữa vì đã ghi realtime rồi
    }
}