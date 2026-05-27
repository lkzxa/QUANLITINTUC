<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="../layout/header.jsp"/>

<div class="admin-page-header">
    <h2>Quản lý Newsletter</h2>
</div>

<div class="admin-form" style="max-width:400px; margin-bottom:20px;">
    <h4>Thêm email đăng ký</h4>
    <form action="${pageContext.request.contextPath}/admin/newsletter" method="post" class="form-inline">
        <input type="email" name="email" class="form-control" placeholder="Nhập email" required>
        <button type="submit" class="btn-primary">Thêm</button>
    </form>
</div>

<div class="table-responsive">
    <table class="admin-table">
        <thead>
            <tr>
                <th>#</th>
                <th>Email</th>
                <th>Trạng thái</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty newsletters}">
                    <tr><td colspan="4" class="text-center">Chưa có email nào đăng ký.</td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="nl" items="${newsletters}" varStatus="st">
                        <tr>
                            <td>${st.count}</td>
                            <td>${nl.email}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${nl.enabled}">
                                        <span class="badge-success">Hoạt động</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge-gray">Đã hủy</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td class="action-col">
                                <c:choose>
                                    <c:when test="${nl.enabled}">
                                        <a href="${pageContext.request.contextPath}/admin/newsletter?action=disable&email=${nl.email}"
                                           class="btn-sm btn-warning">Tắt</a>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="${pageContext.request.contextPath}/admin/newsletter?action=enable&email=${nl.email}"
                                           class="btn-sm btn-success">Bật</a>
                                    </c:otherwise>
                                </c:choose>
                                <a href="${pageContext.request.contextPath}/admin/newsletter?action=delete&email=${nl.email}"
                                   class="btn-sm btn-danger"
                                   onclick="return confirm('Xác nhận xóa email này?')">Xóa</a>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>

<jsp:include page="../layout/footer.jsp"/>
