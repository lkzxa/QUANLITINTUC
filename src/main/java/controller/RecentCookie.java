package controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.LinkedList;
import java.util.stream.Collectors;

/**
 * Helper đọc/ghi cookie "recentNews" (danh sách id tin đã xem gần đây).
 * Dùng separator "-" để không phải URL-encode (cookie-safe, tránh lỗi parse).
 */
final class RecentCookie {
    static final String NAME = "recentNews";
    static final String SEP = "-";
    static final int MAX_ITEMS = 5;
    static final int MAX_AGE_SECONDS = 7 * 24 * 60 * 60;

    private RecentCookie() {}

    static LinkedList<Integer> read(HttpServletRequest req) {
        LinkedList<Integer> ids = new LinkedList<>();
        Cookie[] cookies = req.getCookies();
        if (cookies == null) return ids;

        // Nếu browser còn cookie cũ với path khác (legacy), có thể có nhiều cookie cùng tên.
        // Chọn cookie có giá trị dài nhất (thường là cookie mới nhất, có nhiều id nhất).
        String chosen = null;
        for (Cookie c : cookies) {
            if (NAME.equals(c.getName())) {
                String v = c.getValue();
                if (v != null && (chosen == null || v.length() > chosen.length())) {
                    chosen = v;
                }
            }
        }
        if (chosen == null || chosen.isEmpty()) return ids;

        // Hỗ trợ cả format mới (-) lẫn format cũ (URL-encoded comma): replace %2C -> ,
        String normalized = chosen.replace("%2C", ",").replace("%2c", ",");
        for (String part : normalized.split("[-,]")) {
            part = part.trim();
            if (part.isEmpty()) continue;
            try { ids.add(Integer.parseInt(part)); } catch (NumberFormatException ignored) {}
        }
        return ids;
    }

    static void write(HttpServletResponse resp, LinkedList<Integer> ids) {
        String value = ids.stream().map(String::valueOf).collect(Collectors.joining(SEP));
        Cookie cookie = new Cookie(NAME, value);
        cookie.setMaxAge(MAX_AGE_SECONDS);
        cookie.setPath("/");
        resp.addCookie(cookie);
    }
}
