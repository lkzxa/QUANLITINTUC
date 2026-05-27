package controller;

import dao.CategoryDAO;
import dao.NewsDAO;
import entity.Category;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class NewsListServlet extends HttpServlet {

    private final NewsDAO newsDAO = new NewsDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String catIdStr = req.getParameter("categoryId");

        // Ghi nhớ URL trang danh sách hiện tại (kèm query string) làm điểm quay về
        // và reset cờ tin vừa xem để lần click tiếp theo chắc chắn tăng ViewCount.
        StringBuilder backUrl = new StringBuilder(req.getContextPath()).append("/tin-tuc");
        String qs = req.getQueryString();
        if (qs != null && !qs.isEmpty()) backUrl.append('?').append(qs);
        HttpSession session = req.getSession(true);
        session.setAttribute("lastListUrl", backUrl.toString());
        session.removeAttribute("lastViewedNewsId");

        req.setAttribute("categories", categoryDAO.getAll());

        if (catIdStr != null && !catIdStr.isEmpty()) {
            try {
                int catId = Integer.parseInt(catIdStr);
                Category cat = categoryDAO.getById(catId);
                req.setAttribute("newsList", newsDAO.getByCategory(catId));
                req.setAttribute("currentCategory", cat);
            } catch (NumberFormatException e) {
                req.setAttribute("newsList", newsDAO.getAll());
            }
        } else {
            req.setAttribute("newsList", newsDAO.getAll());
        }

        req.getRequestDispatcher("/WEB-INF/views/newsList.jsp").forward(req, resp);
    }
}
