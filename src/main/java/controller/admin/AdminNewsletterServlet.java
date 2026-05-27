package controller.admin;

import dao.NewsletterDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AdminNewsletterServlet extends HttpServlet {

    private final NewsletterDAO newsletterDAO = new NewsletterDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String email = req.getParameter("email");

        if ("delete".equals(action) && email != null) {
            newsletterDAO.delete(email);
            resp.sendRedirect(req.getContextPath() + "/admin/newsletter");
            return;
        }

        if ("enable".equals(action) && email != null) {
            newsletterDAO.updateEnabled(email, true);
            resp.sendRedirect(req.getContextPath() + "/admin/newsletter");
            return;
        }

        if ("disable".equals(action) && email != null) {
            newsletterDAO.updateEnabled(email, false);
            resp.sendRedirect(req.getContextPath() + "/admin/newsletter");
            return;
        }

        req.setAttribute("newsletters", newsletterDAO.getAll());
        req.getRequestDispatcher("/WEB-INF/views/admin/newsletter/list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String email = req.getParameter("email");
        if (email != null && !email.trim().isEmpty()) {
            if (!newsletterDAO.exists(email.trim())) {
                newsletterDAO.insert(email.trim());
            }
        }
        resp.sendRedirect(req.getContextPath() + "/admin/newsletter");
    }
}
