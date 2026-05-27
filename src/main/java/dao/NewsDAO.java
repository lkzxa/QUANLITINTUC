package dao;

import entity.News;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NewsDAO {

    public List<News> getTop5Hot() {
        String sql = "SELECT n.*, u.Fullname as AuthorName, c.Name as CategoryName " +
                     "FROM News n LEFT JOIN Users u ON n.Author=u.Id " +
                     "LEFT JOIN Categories c ON n.CategoryId=c.Id " +
                     "ORDER BY n.ViewCount DESC LIMIT 5";
        return query(sql);
    }

    public List<News> getTop5Newest() {
        String sql = "SELECT n.*, u.Fullname as AuthorName, c.Name as CategoryName " +
                     "FROM News n LEFT JOIN Users u ON n.Author=u.Id " +
                     "LEFT JOIN Categories c ON n.CategoryId=c.Id " +
                     "ORDER BY n.PostedDate DESC LIMIT 5";
        return query(sql);
    }

    public List<News> getHomePage() {
        String sql = "SELECT n.*, u.Fullname as AuthorName, c.Name as CategoryName " +
                     "FROM News n LEFT JOIN Users u ON n.Author=u.Id " +
                     "LEFT JOIN Categories c ON n.CategoryId=c.Id " +
                     "WHERE n.Home = 1 ORDER BY n.PostedDate DESC";
        return query(sql);
    }

    public List<News> getByCategory(int categoryId) {
        String sql = "SELECT n.*, u.Fullname as AuthorName, c.Name as CategoryName " +
                     "FROM News n LEFT JOIN Users u ON n.Author=u.Id " +
                     "LEFT JOIN Categories c ON n.CategoryId=c.Id " +
                     "WHERE n.CategoryId = ? ORDER BY n.PostedDate DESC";
        return queryWithParam(sql, categoryId);
    }

    public List<News> getRelated(int categoryId, int excludeId) {
        String sql = "SELECT n.*, u.Fullname as AuthorName, c.Name as CategoryName " +
                     "FROM News n LEFT JOIN Users u ON n.Author=u.Id " +
                     "LEFT JOIN Categories c ON n.CategoryId=c.Id " +
                     "WHERE n.CategoryId = ? AND n.Id != ? ORDER BY n.PostedDate DESC LIMIT 5";
        List<News> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ps.setInt(2, excludeId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<News> getByIds(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ids.size(); i++) {
            sb.append(i == 0 ? "?" : ",?");
        }
        String sql = "SELECT n.*, u.Fullname as AuthorName, c.Name as CategoryName " +
                     "FROM News n LEFT JOIN Users u ON n.Author=u.Id " +
                     "LEFT JOIN Categories c ON n.CategoryId=c.Id " +
                     "WHERE n.Id IN (" + sb + ")";
        List<News> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < ids.size(); i++) ps.setInt(i + 1, ids.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<News> getAll() {
        String sql = "SELECT n.*, u.Fullname as AuthorName, c.Name as CategoryName " +
                     "FROM News n LEFT JOIN Users u ON n.Author=u.Id " +
                     "LEFT JOIN Categories c ON n.CategoryId=c.Id " +
                     "ORDER BY n.PostedDate DESC";
        return query(sql);
    }

    public List<News> getByAuthor(int authorId) {
        String sql = "SELECT n.*, u.Fullname as AuthorName, c.Name as CategoryName " +
                     "FROM News n LEFT JOIN Users u ON n.Author=u.Id " +
                     "LEFT JOIN Categories c ON n.CategoryId=c.Id " +
                     "WHERE n.Author = ? ORDER BY n.PostedDate DESC";
        return queryWithParam(sql, authorId);
    }

    public News getById(int id) {
        String sql = "SELECT n.*, u.Fullname as AuthorName, c.Name as CategoryName " +
                     "FROM News n LEFT JOIN Users u ON n.Author=u.Id " +
                     "LEFT JOIN Categories c ON n.CategoryId=c.Id " +
                     "WHERE n.Id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public boolean insert(News n) {
        String sql = "INSERT INTO News (Title, Content, Image, PostedDate, Author, ViewCount, CategoryId, Home) " +
                     "VALUES (?, ?, ?, NOW(), ?, 0, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, n.getTitle());
            ps.setString(2, n.getContent());
            ps.setString(3, n.getImage());
            ps.setInt(4, n.getAuthor());
            ps.setInt(5, n.getCategoryId());
            ps.setBoolean(6, n.isHome());
            if (ps.executeUpdate() > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) n.setId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean update(News n) {
        String sql = "UPDATE News SET Title=?, Content=?, Image=?, CategoryId=?, Home=? WHERE Id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, n.getTitle());
            ps.setString(2, n.getContent());
            ps.setString(3, n.getImage());
            ps.setInt(4, n.getCategoryId());
            ps.setBoolean(5, n.isHome());
            ps.setInt(6, n.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM News WHERE Id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public void incrementViewCount(int id) {
        String sql = "UPDATE News SET ViewCount = ViewCount + 1 WHERE Id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private List<News> query(String sql) {
        List<News> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    private List<News> queryWithParam(String sql, int param) {
        List<News> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, param);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    private News map(ResultSet rs) throws SQLException {
        News n = new News();
        n.setId(rs.getInt("Id"));
        n.setTitle(rs.getString("Title"));
        n.setContent(rs.getString("Content"));
        n.setImage(rs.getString("Image"));
        n.setPostedDate(rs.getTimestamp("PostedDate"));
        n.setAuthor(rs.getInt("Author"));
        n.setViewCount(rs.getInt("ViewCount"));
        n.setCategoryId(rs.getInt("CategoryId"));
        n.setHome(rs.getBoolean("Home"));
        try { n.setAuthorName(rs.getString("AuthorName")); } catch (SQLException ignored) {}
        try { n.setCategoryName(rs.getString("CategoryName")); } catch (SQLException ignored) {}
        return n;
    }
}
