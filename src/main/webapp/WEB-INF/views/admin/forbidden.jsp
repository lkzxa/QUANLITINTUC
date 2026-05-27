<%@ page contentType="text/html;charset=UTF-8" %>
<jsp:include page="layout/header.jsp"/>
<div class="admin-page-header">
    <h2>Không có quyền truy cập</h2>
</div>
<div class="alert alert-danger">
    Bạn không có quyền truy cập trang này. Chỉ quản trị viên mới được phép.
</div>
<a href="${pageContext.request.contextPath}/admin/tin-tuc" class="btn-primary">← Quay lại</a>
<jsp:include page="layout/footer.jsp"/>
