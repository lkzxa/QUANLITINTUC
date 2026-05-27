package entity;

import java.sql.Timestamp;

public class News {
    private int id;
    private String title;
    private String content;
    private String image;
    private Timestamp postedDate;
    private int author;
    private int viewCount;
    private int categoryId;
    private boolean home;

    // Thông tin join
    private String authorName;
    private String categoryName;

    public News() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public Timestamp getPostedDate() { return postedDate; }
    public void setPostedDate(Timestamp postedDate) { this.postedDate = postedDate; }

    public int getAuthor() { return author; }
    public void setAuthor(int author) { this.author = author; }

    public int getViewCount() { return viewCount; }
    public void setViewCount(int viewCount) { this.viewCount = viewCount; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public boolean isHome() { return home; }
    public void setHome(boolean home) { this.home = home; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    // Lấy tóm tắt nội dung (200 ký tự đầu)
    public String getSummary() {
        if (content == null) return "";
        String plain = content.replaceAll("<[^>]+>", "");
        return plain.length() > 200 ? plain.substring(0, 200) + "..." : plain;
    }
}
