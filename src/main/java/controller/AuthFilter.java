package controller;

import entity.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("loggedUser") : null;

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/dang-nhap");
            return;
        }

        String uri = request.getRequestURI();

        // Các trang chỉ dành cho quản trị
        boolean adminOnlyPage = uri.contains("/admin/loai-tin")
                || uri.contains("/admin/nguoi-dung")
                || uri.contains("/admin/newsletter");

        if (adminOnlyPage && !user.isRole()) {
            request.setAttribute("error", "Bạn không có quyền truy cập trang này.");
            request.getRequestDispatcher("/WEB-INF/views/admin/forbidden.jsp").forward(request, response);
            return;
        }

        chain.doFilter(req, res);
    }
}
