package boiz.sof3012.filter;

import jakarta.servlet.*;

import java.io.IOException;

public class Filter2 implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        System.out.println("Filter 2: " + request.getAttribute("hello"));
        chain.doFilter(request, response);
    }
}
