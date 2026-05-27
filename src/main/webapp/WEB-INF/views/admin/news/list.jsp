<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="../layout/header.jsp"/>

<div class="admin-page-header">
    <h2>Quản lý Tin tức</h2>
    <a href="${pageContext.request.contextPath}/admin/tin-tuc?action=add" class="btn-primary">+ Thêm bản tin</a>
</div>

<c:if test="${not empty sessionScope.successMsg}">
    <div class="alert alert-success">${sessionScope.successMsg}</div>
    <c:remove var="successMsg" scope="session"/>
</c:if>

<div class="table-responsive">
    <table class="admin-table">
        <thead>
            <tr>
                <th>#</th>
                <th>Tiêu đề</th>
                <th>Loại tin</th>
                <th>Tác giả</th>
                <th>Ngày đăng</th>
                <th>Lượt xem</th>
                <th>Trang nhất</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty newsList}">
                    <tr><td colspan="8" class="text-center">Chưa có bản tin nào.</td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="n" items="${newsList}" varStatus="st">
                        <tr>
                            <td>${st.count}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}" target="_blank">
                                    ${n.title}
                                </a>
                            </td>
                            <td>${n.categoryName}</td>
                            <td>${n.authorName}</td>
                            <td><fmt:formatDate value="${n.postedDate}" pattern="dd/MM/yyyy HH:mm"/></td>
                            <td>${n.viewCount}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${n.home}"><span class="badge-success">Có</span></c:when>
                                    <c:otherwise><span class="badge-gray">Không</span></c:otherwise>
                                </c:choose>
                            </td>
                            <td class="action-col">
                                <a href="${pageContext.request.contextPath}/admin/tin-tuc?action=edit&id=${n.id}" class="btn-sm btn-warning">Sửa</a>
                                <a href="${pageContext.request.contextPath}/admin/tin-tuc?action=delete&id=${n.id}"
                                   class="btn-sm btn-danger"
                                   onclick="return confirm('Xác nhận xóa bản tin này?')">Xóa</a>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>

<jsp:include page="../layout/footer.jsp"/>
