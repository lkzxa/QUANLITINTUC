<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin - XYZ News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="admin-body">

<header class="admin-header">
    <div class="admin-header-left">
        <a href="${pageContext.request.contextPath}/admin/tin-tuc" class="admin-logo">
            <span class="logo-xyz">XYZ</span> Admin
        </a>
    </div>
    <div class="admin-header-right">
        <span>Xin chào, <strong>${sessionScope.loggedUser.fullname}</strong>
            (${sessionScope.loggedUser.role ? 'Quản trị' : 'Phóng viên'})</span>
        <a href="${pageContext.request.contextPath}/" target="_blank" class="btn-sm">Xem trang</a>
        <a href="${pageContext.request.contextPath}/dang-xuat" class="btn-sm btn-danger">Đăng xuất</a>
    </div>
</header>

<div class="admin-container">
    <nav class="admin-sidebar">
        <ul>
            <li>
                <a href="${pageContext.request.contextPath}/admin/tin-tuc"
                   class="${requestScope['javax.servlet.forward.request_uri'].contains('tin-tuc') ? 'active' : ''}">
                    📰 Quản lý Tin tức
                </a>
            </li>
            <c:if test="${sessionScope.loggedUser.role}">
                <li>
                    <a href="${pageContext.request.contextPath}/admin/loai-tin"
                       class="${requestScope['javax.servlet.forward.request_uri'].contains('loai-tin') ? 'active' : ''}">
                        📁 Quản lý Loại tin
                    </a>
                </li>
                <li>
                    <a href="${pageContext.request.contextPath}/admin/nguoi-dung"
                       class="${requestScope['javax.servlet.forward.request_uri'].contains('nguoi-dung') ? 'active' : ''}">
                        👤 Quản lý Người dùng
                    </a>
                </li>
                <li>
                    <a href="${pageContext.request.contextPath}/admin/newsletter"
                       class="${requestScope['javax.servlet.forward.request_uri'].contains('newsletter') ? 'active' : ''}">
                        ✉ Quản lý Newsletter
                    </a>
                </li>
            </c:if>
        </ul>
    </nav>
    <main class="admin-main">
