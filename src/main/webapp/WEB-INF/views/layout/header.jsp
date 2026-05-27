<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>XYZ News - Truyền Thông XYZ</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<header class="site-header">
    <div class="container">
        <a href="${pageContext.request.contextPath}/" class="logo">
            <span class="logo-xyz">XYZ</span> News
        </a>
        <div class="header-right">
            <a href="${pageContext.request.contextPath}/dang-nhap" class="btn-login">Đăng nhập</a>
        </div>
    </div>
</header>

<nav class="main-nav">
    <div class="container">
        <ul class="nav-menu">
            <li><a href="${pageContext.request.contextPath}/">Trang chủ</a></li>
            <c:forEach var="cat" items="${categories}">
                <li>
                    <a href="${pageContext.request.contextPath}/tin-tuc?categoryId=${cat.id}">
                        ${cat.name}
                    </a>
                </li>
            </c:forEach>
        </ul>
    </div>
</nav>
