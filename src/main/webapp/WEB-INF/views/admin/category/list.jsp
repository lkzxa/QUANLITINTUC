<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="../layout/header.jsp"/>

<div class="admin-page-header">
    <h2>Quản lý Loại tin</h2>
    <a href="${pageContext.request.contextPath}/admin/loai-tin?action=add" class="btn-primary">+ Thêm loại tin</a>
</div>

<div class="table-responsive">
    <table class="admin-table">
        <thead>
            <tr>
                <th>#</th>
                <th>Tên loại tin</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty categories}">
                    <tr><td colspan="3" class="text-center">Chưa có loại tin nào.</td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="cat" items="${categories}" varStatus="st">
                        <tr>
                            <td>${st.count}</td>
                            <td>${cat.name}</td>
                            <td class="action-col">
                                <a href="${pageContext.request.contextPath}/admin/loai-tin?action=edit&id=${cat.id}"
                                   class="btn-sm btn-warning">Sửa</a>
                                <a href="${pageContext.request.contextPath}/admin/loai-tin?action=delete&id=${cat.id}"
                                   class="btn-sm btn-danger"
                                   onclick="return confirm('Xác nhận xóa loại tin này?')">Xóa</a>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>

<jsp:include page="../layout/footer.jsp"/>
