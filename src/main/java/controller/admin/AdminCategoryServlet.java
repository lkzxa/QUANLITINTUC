package controller.admin;

import dao.CategoryDAO;
import entity.Category;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AdminCategoryServlet extends HttpServlet {

    private final CategoryDAO categoryDAO = new CategoryDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("add".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/views/admin/category/form.jsp").forward(req, resp);

        } else if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            req.setAttribute("category", categoryDAO.getById(id));
            req.getRequestDispatcher("/WEB-INF/views/admin/category/form.jsp").forward(req, resp);

        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            categoryDAO.delete(id);
            resp.sendRedirect(req.getContextPath() + "/admin/loai-tin");

        } else {
            req.setAttribute("categories", categoryDAO.getAll());
            req.getRequestDispatcher("/WEB-INF/views/admin/category/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String name = req.getParameter("name");

        if (name == null || name.trim().isEmpty()) {
            req.setAttribute("error", "Tên loại tin không được để trống.");
            req.getRequestDispatcher("/WEB-INF/views/admin/category/form.jsp").forward(req, resp);
            return;
        }

        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            categoryDAO.update(new Category(id, name.trim()));
        } else {
            categoryDAO.insert(new Category(0, name.trim()));
        }

        resp.sendRedirect(req.getContextPath() + "/admin/loai-tin");
    }
}
