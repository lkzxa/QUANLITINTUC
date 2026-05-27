<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="../layout/header.jsp"/>

<div class="admin-page-header">
    <h2>Quản lý Người dùng</h2>
    <a href="${pageContext.request.contextPath}/admin/nguoi-dung?action=add" class="btn-primary">+ Thêm người dùng</a>
</div>

<div class="table-responsive">
    <table class="admin-table">
        <thead>
            <tr>
                <th>#</th>
                <th>Họ tên</th>
                <th>Email</th>
                <th>Điện thoại</th>
                <th>Ngày sinh</th>
                <th>Giới tính</th>
                <th>Vai trò</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty users}">
                    <tr><td colspan="8" class="text-center">Chưa có người dùng nào.</td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="u" items="${users}" varStatus="st">
                        <tr>
                            <td>${st.count}</td>
                            <td>${u.fullname}</td>
                            <td>${u.email}</td>
                            <td>${u.mobile}</td>
                            <td><fmt:formatDate value="${u.birthday}" pattern="dd/MM/yyyy"/></td>
                            <td>${u.gender ? 'Nam' : 'Nữ'}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${u.role}"><span class="badge-primary">Quản trị</span></c:when>
                                    <c:otherwise><span class="badge-info">Phóng viên</span></c:otherwise>
                                </c:choose>
                            </td>
                            <td class="action-col">
                                <a href="${pageContext.request.contextPath}/admin/nguoi-dung?action=edit&id=${u.id}"
                                   class="btn-sm btn-warning">Sửa</a>
                                <c:if test="${sessionScope.loggedUser.id != u.id}">
                                    <a href="${pageContext.request.contextPath}/admin/nguoi-dung?action=delete&id=${u.id}"
                                       class="btn-sm btn-danger"
                                       onclick="return confirm('Xác nhận xóa người dùng này?')">Xóa</a>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>

<jsp:include page="../layout/footer.jsp"/>
