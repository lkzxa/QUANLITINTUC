<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="../layout/header.jsp"/>

<div class="admin-page-header">
    <h2>${not empty category ? 'Sửa loại tin' : 'Thêm loại tin'}</h2>
    <a href="${pageContext.request.contextPath}/admin/loai-tin" class="btn-sm">← Quay lại</a>
</div>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>

<form action="${pageContext.request.contextPath}/admin/loai-tin" method="post" class="admin-form">
    <input type="hidden" name="action" value="${not empty category ? 'edit' : 'add'}">
    <c:if test="${not empty category}">
        <input type="hidden" name="id" value="${category.id}">
    </c:if>

    <div class="form-group">
        <label>Tên loại tin <span class="required">*</span></label>
        <input type="text" name="name" class="form-control"
               value="${not empty category ? category.name : ''}"
               required placeholder="Nhập tên loại tin">
    </div>

    <div class="form-actions">
        <button type="submit" class="btn-primary">
            ${not empty category ? 'Cập nhật' : 'Thêm loại tin'}
        </button>
        <a href="${pageContext.request.contextPath}/admin/loai-tin" class="btn-secondary">Hủy</a>
    </div>
</form>

<jsp:include page="../layout/footer.jsp"/>
