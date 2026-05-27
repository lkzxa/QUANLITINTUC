package controller;

import dao.NewsletterDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class NewsletterServlet extends HttpServlet {

    private final NewsletterDAO newsletterDAO = new NewsletterDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String email = req.getParameter("email");
        String msg, type;

        if (email == null || email.trim().isEmpty()) {
            msg  = "Vui lòng nhập địa chỉ email.";
            type = "error";
        } else if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            msg  = "Email không hợp lệ.";
            type = "error";
        } else if (newsletterDAO.exists(email.trim())) {
            msg  = "Email này đã được đăng ký nhận tin.";
            type = "info";
        } else if (newsletterDAO.insert(email.trim())) {
            msg  = "Đăng ký nhận tin thành công! Cảm ơn bạn.";
            type = "success";
        } else {
            msg  = "Đã xảy ra lỗi, vui lòng thử lại.";
            type = "error";
        }

        // Dùng session flash để hiện thông báo sau redirect
        HttpSession session = req.getSession();
        session.setAttribute("nlMessage", msg);
        session.setAttribute("nlType", type);

        resp.sendRedirect(req.getContextPath() + "/home");
    }
}
