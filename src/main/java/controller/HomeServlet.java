package controller;

import dao.CategoryDAO;
import dao.NewsDAO;
import entity.News;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class HomeServlet extends HttpServlet {

    private final NewsDAO newsDAO = new NewsDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Ghi nhớ trang này làm điểm quay về cho nút "Quay lại danh sách"
        // và reset cờ tin vừa xem để lần click tiếp theo chắc chắn tăng ViewCount.
        HttpSession session = req.getSession(true);
        session.setAttribute("lastListUrl", req.getContextPath() + "/home");
        session.removeAttribute("lastViewedNewsId");

        req.setAttribute("categories", categoryDAO.getAll());
        req.setAttribute("top5Hot", newsDAO.getTop5Hot());
        req.setAttribute("top5Newest", newsDAO.getTop5Newest());
        req.setAttribute("homeNews", newsDAO.getHomePage());

        // Cookie: lấy danh sách bản tin đã xem gần đây
        req.setAttribute("recentViewed", getRecentViewedNews(req));

        req.getRequestDispatcher("/WEB-INF/views/index.jsp").forward(req, resp);
    }

    private List<News> getRecentViewedNews(HttpServletRequest req) {
        LinkedList<Integer> ids = RecentCookie.read(req);
        if (ids.isEmpty()) return new ArrayList<>();

        // Giữ đúng thứ tự "vừa xem gần nhất ở đầu" (DAO trả theo thứ tự DB nên cần sắp lại).
        List<News> fetched = newsDAO.getByIds(ids);
        List<News> ordered = new ArrayList<>(fetched.size());
        for (Integer id : ids) {
            for (News n : fetched) {
                if (n.getId() == id) { ordered.add(n); break; }
            }
        }
        return ordered;
    }
}
