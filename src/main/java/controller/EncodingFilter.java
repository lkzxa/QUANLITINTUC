package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class EncodingFilter implements Filter {
    private String encoding = "UTF-8";

    @Override
    public void init(FilterConfig config) {
        String enc = config.getInitParameter("encoding");
        if (enc != null) encoding = enc;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        request.setCharacterEncoding(encoding);

        // Chỉ set charset cho dynamic content (JSP/Servlet), không áp dụng cho file tĩnh
        String uri = ((HttpServletRequest) request).getRequestURI();
        boolean isStatic = uri.endsWith(".css") || uri.endsWith(".js")
                || uri.endsWith(".png") || uri.endsWith(".jpg")
                || uri.endsWith(".gif") || uri.endsWith(".ico")
                || uri.endsWith(".mp4") || uri.endsWith(".woff")
                || uri.endsWith(".woff2") || uri.endsWith(".ttf");

        if (!isStatic) {
            response.setCharacterEncoding(encoding);
        }

        chain.doFilter(request, response);
    }
}
