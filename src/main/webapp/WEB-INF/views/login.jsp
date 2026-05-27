<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng nhập - XYZ News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="login-page">

<div class="login-wrapper">
    <div class="login-box">
        <div class="login-header">
            <h2><span class="logo-xyz">XYZ</span> News</h2>
            <p>Trang quản trị hệ thống</p>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/dang-nhap" method="post">
            <div class="form-group">
                <label>Email</label>
                <input type="email" name="email" placeholder="Nhập email" required
                       value="${not empty param.email ? param.email : ''}">
            </div>
            <div class="form-group">
                <label>Mật khẩu</label>
                <input type="password" name="password" placeholder="Nhập mật khẩu" required>
            </div>
            <button type="submit" class="btn-primary btn-block btn-lg">Đăng nhập</button>
        </form>

        <div class="login-footer">
            <a href="${pageContext.request.contextPath}/">← Quay về trang chủ</a>
        </div>
    </div>
</div>

</body>
</html>
