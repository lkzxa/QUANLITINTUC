package controller.admin;

import dao.UserDAO;
import entity.User;
import util.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

public class AdminUserServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("add".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/views/admin/user/form.jsp").forward(req, resp);

        } else if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            req.setAttribute("user", userDAO.getById(id));
            req.getRequestDispatcher("/WEB-INF/views/admin/user/form.jsp").forward(req, resp);

        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            User loggedUser = (User) req.getSession().getAttribute("loggedUser");
            if (loggedUser.getId() != id) { // Không tự xóa mình
                userDAO.delete(id);
            }
            resp.sendRedirect(req.getContextPath() + "/admin/nguoi-dung");

        } else {
            req.setAttribute("users", userDAO.getAll());
            req.getRequestDispatcher("/WEB-INF/views/admin/user/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String fullname = req.getParameter("fullname");
        String email = req.getParameter("email");
        String mobile = req.getParameter("mobile");
        String birthdayStr = req.getParameter("birthday");
        String genderStr = req.getParameter("gender");
        String roleStr = req.getParameter("role");
        String password = req.getParameter("password");

        if (fullname == null || fullname.trim().isEmpty() || email == null || email.trim().isEmpty()) {
            req.setAttribute("error", "Họ tên và email không được để trống.");
            req.getRequestDispatcher("/WEB-INF/views/admin/user/form.jsp").forward(req, resp);
            return;
        }

        User u = new User();
        u.setFullname(fullname.trim());
        u.setEmail(email.trim());
        u.setMobile(mobile);
        u.setGender("1".equals(genderStr));
        u.setRole("1".equals(roleStr));
        if (birthdayStr != null && !birthdayStr.isEmpty()) {
            try { u.setBirthday(Date.valueOf(birthdayStr)); } catch (Exception ignored) {}
        }

        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            u.setId(id);
            userDAO.update(u);
            if (password != null && !password.trim().isEmpty()) {
                userDAO.updatePassword(id, PasswordUtil.md5(password.trim()));
            }
        } else {
            if (password == null || password.trim().isEmpty()) {
                req.setAttribute("error", "Mật khẩu không được để trống.");
                req.getRequestDispatcher("/WEB-INF/views/admin/user/form.jsp").forward(req, resp);
                return;
            }
            if (userDAO.emailExists(email.trim())) {
                req.setAttribute("error", "Email đã tồn tại trong hệ thống.");
                req.getRequestDispatcher("/WEB-INF/views/admin/user/form.jsp").forward(req, resp);
                return;
            }
            u.setPassword(PasswordUtil.md5(password.trim()));
            userDAO.insert(u);
        }

        resp.sendRedirect(req.getContextPath() + "/admin/nguoi-dung");
    }
}
