package controller;

import dao.CategoryDAO;
import dao.NewsDAO;
import entity.News;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.LinkedList;

public class NewsDetailServlet extends HttpServlet {

    private final NewsDAO newsDAO = new NewsDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr == null) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }

        News news = newsDAO.getById(id);
        if (news == null) {
            resp.sendError(404);
            return;
        }

        HttpSession session = req.getSession(true);

        // Tăng ViewCount nếu user vừa tới từ chỗ khác (không phải F5 trên chính tin này).
        // Mỗi khi vào trang danh sách (/home, /tin-tuc) thì cờ này được reset → click lại tin sẽ tăng.
        Integer lastViewedId = (Integer) session.getAttribute("lastViewedNewsId");
        if (lastViewedId == null || lastViewedId != id) {
            newsDAO.incrementViewCount(id);
            news.setViewCount(news.getViewCount() + 1);
            session.setAttribute("lastViewedNewsId", id);
        }

        // Cập nhật cookie lịch sử đọc
        updateRecentCookie(req, resp, id);

        // URL quay lại trang danh sách: ưu tiên session, fallback /home
        String backUrl = (String) session.getAttribute("lastListUrl");
        if (backUrl == null || backUrl.isEmpty()) {
            backUrl = req.getContextPath() + "/home";
        }

        req.setAttribute("news", news);
        req.setAttribute("backUrl", backUrl);
        req.setAttribute("categories", categoryDAO.getAll());
        req.setAttribute("relatedNews", newsDAO.getRelated(news.getCategoryId(), id));

        req.getRequestDispatcher("/WEB-INF/views/newsDetail.jsp").forward(req, resp);
    }

    private void updateRecentCookie(HttpServletRequest req, HttpServletResponse resp, int newsId) {
        LinkedList<Integer> ids = RecentCookie.read(req);
        ids.remove(Integer.valueOf(newsId));
        ids.addFirst(newsId);
        while (ids.size() > 5) ids.removeLast();
        RecentCookie.write(resp, ids);
    }
}
