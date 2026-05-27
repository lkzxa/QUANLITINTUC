<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<footer class="site-footer">
    <div class="container">
        <div class="footer-grid">

            <div class="footer-col footer-about">
                <h3 class="footer-brand"><span class="logo-xyz">XYZ</span> News</h3>
                <p>Kênh truyền thông cập nhật tin tức nhanh nhất, chính xác nhất Việt Nam.</p>
                <p class="footer-tagline">"Tin tức tin cậy — Cập nhật từng phút"</p>
            </div>

            <div class="footer-col">
                <h3>Chuyên mục</h3>
                <ul>
                    <c:forEach var="cat" items="${categories}">
                        <li><a href="${pageContext.request.contextPath}/tin-tuc?categoryId=${cat.id}">${cat.name}</a></li>
                    </c:forEach>
                </ul>
            </div>

            <div class="footer-col">
                <h3>Liên hệ</h3>
                <ul class="footer-contact">
                    <li><span class="lbl">Địa chỉ:</span> 80/68 Đ, Dương Quảng Hàm, An Nhơn, Hồ Chí Minh</li>
                    <li><span class="lbl">Hotline:</span> 0932XXXXXX</li>
                    <li><span class="lbl">Email:</span> contact@xyznews.vn</li>
                    <li><span class="lbl">Giờ làm việc:</span> 08:00 - 22:00 (T2 - CN)</li>
                </ul>
            </div>

            <div class="footer-col">
                <h3>Đăng ký nhận tin</h3>
                <p class="footer-small">Nhận tin tức mới nhất mỗi ngày qua email của bạn.</p>
                <form action="${pageContext.request.contextPath}/dang-ky-tin" method="post" class="footer-form">
                    <input type="email" name="email" placeholder="Nhập email của bạn" required>
                    <button type="submit">Đăng ký ngay</button>
                </form>
                <c:if test="${not empty sessionScope.nlMessage}">
                    <p class="${sessionScope.nlType == 'success' ? 'text-success' : 'text-danger'}">${sessionScope.nlMessage}</p>
                </c:if>
            </div>

        </div>

        <div class="footer-bottom">
            <p>&copy; 2026 <strong>TRUYỀN THÔNG XYZ</strong>. All rights reserved.</p>
        </div>
    </div>
</footer>
</body>
</html>
