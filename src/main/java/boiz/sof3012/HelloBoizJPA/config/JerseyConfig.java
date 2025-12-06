package boiz.sof3012.HelloBoizJPA.config; // Đảm bảo package này khớp với web.xml

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

// Quan trọng: Phải kế thừa từ Application
// Và @ApplicationPath phải khớp với <url-pattern> trong web.xml
@ApplicationPath("api") // Khớp với <url-pattern>/api/*</url-pattern>
public class JerseyConfig extends Application {
    // Bạn có thể để trống class này,
    // Jersey sẽ tự động quét (scan) các class API
    // có @Path trong dự án của bạn.
}