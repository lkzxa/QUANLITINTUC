<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="layout/header.jsp"/>

<div class="container main-content">
    <div class="home-grid">
        <main class="main-col">
            <article class="news-detail">
                <!-- Nút quay lại danh sách -->
                <div class="nav-buttons">
                    <a href="${backUrl}" class="nav-btn nav-back">← Quay lại danh sách</a>
                </div>

                <div class="breadcrumb">
                    <a href="${pageContext.request.contextPath}/">Trang chủ</a> &rsaquo;
                    <a href="${pageContext.request.contextPath}/tin-tuc?categoryId=${news.categoryId}">${news.categoryName}</a> &rsaquo;
                    <span>${news.title}</span>
                </div>

                <h1 class="news-title">${news.title}</h1>

                <div class="news-info">
                    <span>✍ <strong>${news.authorName}</strong></span>
                    <span>📂 <a href="${pageContext.request.contextPath}/tin-tuc?categoryId=${news.categoryId}">${news.categoryName}</a></span>
                    <span>📅 <fmt:formatDate value="${news.postedDate}" pattern="dd/MM/yyyy HH:mm"/></span>
                    <span>👁 ${news.viewCount} lượt xem</span>
                </div>

                <c:if test="${not empty news.image}">
                    <div class="news-image">
                        <img src="${pageContext.request.contextPath}/media/${news.image}" alt="${news.title}">
                    </div>
                </c:if>

                <div class="news-content">
                    ${news.content}
                </div>
            </article>

            <!-- Tin cùng loại -->
            <c:if test="${not empty relatedNews}">
                <section class="related-section">
                    <h3 class="section-title">Tin cùng chuyên mục</h3>
                    <div class="news-grid">
                        <c:forEach var="n" items="${relatedNews}">
                            <div class="news-card">
                                <c:if test="${not empty n.image}">
                                    <a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">
                                        <img src="${pageContext.request.contextPath}/media/${n.image}" alt="${n.title}">
                                    </a>
                                </c:if>
                                <div class="news-card-body">
                                    <h4><a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">${n.title}</a></h4>
                                    <span class="news-meta">
                                        <fmt:formatDate value="${n.postedDate}" pattern="dd/MM/yyyy"/>
                                    </span>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </section>
            </c:if>
        </main>

        <aside class="sidebar">
            <div class="sidebar-block">
                <h3 class="sidebar-title">Chuyên mục</h3>
                <ul class="cat-list">
                    <c:forEach var="cat" items="${categories}">
                        <li>
                            <a href="${pageContext.request.contextPath}/tin-tuc?categoryId=${cat.id}">${cat.name}</a>
                        </li>
                    </c:forEach>
                </ul>
            </div>
            <div class="sidebar-block newsletter-block">
                <h3 class="sidebar-title">Đăng ký nhận tin</h3>
                <form action="${pageContext.request.contextPath}/dang-ky-tin" method="post">
                    <input type="email" name="email" placeholder="Email của bạn" required>
                    <button type="submit" class="btn-primary btn-block">Đăng ký</button>
                </form>
            </div>
        </aside>
    </div>
</div>

<jsp:include page="layout/footer.jsp"/>
