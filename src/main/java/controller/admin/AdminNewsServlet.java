package controller.admin;

import dao.CategoryDAO;
import dao.NewsDAO;
import dao.NewsletterDAO;
import entity.News;
import entity.User;
import util.EmailUtil;
import util.FileUploadUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,      // 1MB - file nhỏ hơn giữ trong memory
    maxFileSize      = 10 * 1024 * 1024,  // 10MB max mỗi file
    maxRequestSize   = 20 * 1024 * 1024   // 20MB max toàn request
)
public class AdminNewsServlet extends HttpServlet {

    private final NewsDAO newsDAO = new NewsDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();
    private final NewsletterDAO newsletterDAO = new NewsletterDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        User loggedUser = (User) req.getSession().getAttribute("loggedUser");

        if ("add".equals(action)) {
            req.setAttribute("categories", categoryDAO.getAll());
            req.getRequestDispatcher("/WEB-INF/views/admin/news/form.jsp").forward(req, resp);

        } else if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            News news = newsDAO.getById(id);
            // Phóng viên chỉ được sửa tin của mình
            if (!loggedUser.isRole() && news.getAuthor() != loggedUser.getId()) {
                resp.sendRedirect(req.getContextPath() + "/admin/tin-tuc");
                return;
            }
            req.setAttribute("news", news);
            req.setAttribute("categories", categoryDAO.getAll());
            req.getRequestDispatcher("/WEB-INF/views/admin/news/form.jsp").forward(req, resp);

        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            News news = newsDAO.getById(id);
            if (loggedUser.isRole() || news.getAuthor() == loggedUser.getId()) {
                newsDAO.delete(id);
            }
            resp.sendRedirect(req.getContextPath() + "/admin/tin-tuc");

        } else {
            // Danh sách tin
            List<News> list = loggedUser.isRole()
                    ? newsDAO.getAll()
                    : newsDAO.getByAuthor(loggedUser.getId());
            req.setAttribute("newsList", list);
            req.getRequestDispatcher("/WEB-INF/views/admin/news/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        User loggedUser = (User) req.getSession().getAttribute("loggedUser");

        String uploadDir = req.getServletContext().getRealPath("/") + "media";
        FileUploadUtil.UploadResult upload = FileUploadUtil.processUpload(req, uploadDir);

        String title = upload.fields.getOrDefault("title", "").trim();
        String content = upload.fields.getOrDefault("content", "").trim();
        String categoryIdStr = upload.fields.getOrDefault("categoryId", "0");
        String homeStr = upload.fields.getOrDefault("home", "0");
        String idStr = upload.fields.get("id");
        String existingImage = upload.fields.getOrDefault("existingImage", "");

        if (title.isEmpty()) {
            req.setAttribute("error", "Tiêu đề không được để trống.");
            req.setAttribute("categories", categoryDAO.getAll());
            req.getRequestDispatcher("/WEB-INF/views/admin/news/form.jsp").forward(req, resp);
            return;
        }

        int categoryId = Integer.parseInt(categoryIdStr);
        boolean home = "1".equals(homeStr);
        String image = (upload.savedFileName != null) ? upload.savedFileName : existingImage;

        if ("edit".equals(action) && idStr != null) {
            int id = Integer.parseInt(idStr);
            News news = new News();
            news.setId(id);
            news.setTitle(title);
            news.setContent(content);
            news.setImage(image);
            news.setCategoryId(categoryId);
            news.setHome(home);
            newsDAO.update(news);

        } else {
            // Thêm mới
            News news = new News();
            news.setTitle(title);
            news.setContent(content);
            news.setImage(image);
            news.setCategoryId(categoryId);
            news.setHome(home);
            news.setAuthor(loggedUser.getId());
            boolean inserted = newsDAO.insert(news);

            // Gửi email thông báo cho newsletter
            if (inserted) {
                List<String> emails = newsletterDAO.getActiveEmails();
                String baseUrl = req.getScheme() + "://" + req.getServerName()
                        + ":" + req.getServerPort() + req.getContextPath();
                String link = baseUrl + "/chi-tiet?id=" + news.getId();
                EmailUtil.sendNewsNotification(emails, title, news.getSummary(), link);
            }
        }

        resp.sendRedirect(req.getContextPath() + "/admin/tin-tuc");
    }
}
