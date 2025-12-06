package boiz.sof3012.filter;

import jakarta.servlet.*;

import java.io.IOException;

public class Filter1 implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        req.setAttribute("hello", "Toi la filter 1");
        chain.doFilter(req, res);
    }
}
