<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="../layout/header.jsp"/>

<div class="admin-page-header">
    <h2>${not empty user ? 'Sửa người dùng' : 'Thêm người dùng'}</h2>
    <a href="${pageContext.request.contextPath}/admin/nguoi-dung" class="btn-sm">← Quay lại</a>
</div>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>

<form action="${pageContext.request.contextPath}/admin/nguoi-dung" method="post" class="admin-form">
    <input type="hidden" name="action" value="${not empty user ? 'edit' : 'add'}">
    <c:if test="${not empty user}">
        <input type="hidden" name="id" value="${user.id}">
    </c:if>

    <div class="form-row">
        <div class="form-group half">
            <label>Họ tên <span class="required">*</span></label>
            <input type="text" name="fullname" class="form-control"
                   value="${not empty user ? user.fullname : ''}" required>
        </div>
        <div class="form-group half">
            <label>Email <span class="required">*</span></label>
            <input type="email" name="email" class="form-control"
                   value="${not empty user ? user.email : ''}" required>
        </div>
    </div>

    <div class="form-row">
        <div class="form-group half">
            <label>Mật khẩu ${not empty user ? '(để trống nếu không đổi)' : ''} <c:if test="${empty user}"><span class="required">*</span></c:if></label>
            <input type="password" name="password" class="form-control"
                   ${empty user ? 'required' : ''} placeholder="Nhập mật khẩu">
        </div>
        <div class="form-group half">
            <label>Điện thoại</label>
            <input type="text" name="mobile" class="form-control"
                   value="${not empty user ? user.mobile : ''}">
        </div>
    </div>

    <div class="form-row">
        <div class="form-group half">
            <label>Ngày sinh</label>
            <input type="date" name="birthday" class="form-control"
                   value="${not empty user && not empty user.birthday ? user.birthday : ''}">
        </div>
        <div class="form-group half">
            <label>Giới tính</label>
            <select name="gender" class="form-control">
                <option value="1" ${not empty user && user.gender ? 'selected' : ''}>Nam</option>
                <option value="0" ${not empty user && !user.gender ? 'selected' : ''}>Nữ</option>
            </select>
        </div>
    </div>

    <div class="form-group">
        <label>Vai trò</label>
        <select name="role" class="form-control">
            <option value="0" ${not empty user && !user.role ? 'selected' : ''}>Phóng viên</option>
            <option value="1" ${not empty user && user.role ? 'selected' : ''}>Quản trị</option>
        </select>
    </div>

    <div class="form-actions">
        <button type="submit" class="btn-primary">
            ${not empty user ? 'Cập nhật' : 'Thêm người dùng'}
        </button>
        <a href="${pageContext.request.contextPath}/admin/nguoi-dung" class="btn-secondary">Hủy</a>
    </div>
</form>

<jsp:include page="../layout/footer.jsp"/>
