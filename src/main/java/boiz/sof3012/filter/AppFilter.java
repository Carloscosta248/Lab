package boiz.sof3012.filter;

import boiz.sof3012.dao.LogDAO;
import boiz.sof3012.dao.impl.LogDAOImpl;
import boiz.sof3012.models.Log;
import boiz.sof3012.models.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.util.Date;

@WebFilter("/*")
public class AppFilter implements Filter {

    private LogDAO logDAO = new LogDAOImpl();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        //đầu tiên thiết lập utf-8
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        //tiếp theo là ghi nhân thông tin truy cập( đã đnhap )
        HttpServletRequest req = (HttpServletRequest) request;
        User user = (User) req.getSession().getAttribute("user");

        if(user != null) { // chi ghi log dnhap
            try{
                Log log = Log.builder()
                        .uri(req.getRequestURI())
                        .accessTime(new Date())
                        .username(user.getId()) // co the thay = getFullname
                        .build();
                logDAO.create(log);
            } catch (Exception e) {
                e.printStackTrace(); // log lỗi nhưng không chặn req
            }
        }
        chain.doFilter(request, response);
    }

}
