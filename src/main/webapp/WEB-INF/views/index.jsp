<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="layout/header.jsp"/>

<div class="container main-content">

    <!-- Thông báo newsletter (flash từ session) -->
    <c:if test="${not empty sessionScope.nlMessage}">
        <div class="alert ${sessionScope.nlType == 'success' ? 'alert-success' : (sessionScope.nlType == 'error' ? 'alert-danger' : 'alert-info')}">
            ${sessionScope.nlMessage}
        </div>
        <% session.removeAttribute("nlMessage"); session.removeAttribute("nlType"); %>
    </c:if>

    <div class="home-grid">
        <!-- Nội dung chính -->
        <main class="main-col">

            <!-- Tin trang nhất -->
            <c:if test="${not empty homeNews}">
                <section class="section-block">
                    <h2 class="section-title">Tin Trang Nhất</h2>
                    <div class="news-featured">
                        <c:set var="first" value="${homeNews[0]}"/>
                        <div class="news-big">
                            <c:if test="${not empty first.image}">
                                <a href="${pageContext.request.contextPath}/chi-tiet?id=${first.id}">
                                    <img src="${pageContext.request.contextPath}/media/${first.image}" alt="${first.title}">
                                </a>
                            </c:if>
                            <div class="news-big-body">
                                <span class="badge">${first.categoryName}</span>
                                <h3><a href="${pageContext.request.contextPath}/chi-tiet?id=${first.id}">${first.title}</a></h3>
                                <p>${first.summary}</p>
                                <span class="news-meta">
                                    <fmt:formatDate value="${first.postedDate}" pattern="dd/MM/yyyy HH:mm"/>
                                </span>
                            </div>
                        </div>
                        <div class="news-side-list">
                            <c:forEach var="n" items="${homeNews}" begin="1" end="4">
                                <div class="news-side-item">
                                    <c:if test="${not empty n.image}">
                                        <a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">
                                            <img src="${pageContext.request.contextPath}/media/${n.image}" alt="${n.title}">
                                        </a>
                                    </c:if>
                                    <div>
                                        <span class="badge">${n.categoryName}</span>
                                        <h4><a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">${n.title}</a></h4>
                                        <span class="news-meta">
                                            <fmt:formatDate value="${n.postedDate}" pattern="dd/MM/yyyy"/>
                                        </span>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>
                    </div>
                </section>
            </c:if>

            <!-- 5 Tin Hot Nhất -->
            <section class="section-block">
                <h2 class="section-title hot">5 Tin Hot Nhất</h2>
                <div class="news-grid">
                    <c:forEach var="n" items="${top5Hot}">
                        <div class="news-card">
                            <c:if test="${not empty n.image}">
                                <a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">
                                    <img src="${pageContext.request.contextPath}/media/${n.image}" alt="${n.title}">
                                </a>
                            </c:if>
                            <div class="news-card-body">
                                <span class="badge">${n.categoryName}</span>
                                <h4><a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">${n.title}</a></h4>
                                <div class="news-meta">
                                    <span>👁 ${n.viewCount}</span>
                                    <span><fmt:formatDate value="${n.postedDate}" pattern="dd/MM/yyyy"/></span>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </section>

            <!-- 5 Tin Mới Nhất -->
            <section class="section-block">
                <h2 class="section-title new">5 Tin Mới Nhất</h2>
                <div class="news-list-style">
                    <c:forEach var="n" items="${top5Newest}">
                        <div class="news-list-item">
                            <c:if test="${not empty n.image}">
                                <a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">
                                    <img src="${pageContext.request.contextPath}/media/${n.image}" alt="${n.title}">
                                </a>
                            </c:if>
                            <div class="news-list-body">
                                <span class="badge">${n.categoryName}</span>
                                <h4><a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">${n.title}</a></h4>
                                <p>${n.summary}</p>
                                <span class="news-meta">
                                    <fmt:formatDate value="${n.postedDate}" pattern="dd/MM/yyyy HH:mm"/>
                                </span>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </section>

        </main>

        <!-- Sidebar -->
        <aside class="sidebar">

            <!-- Bạn đã xem gần đây (Cookie) -->
            <c:if test="${not empty recentViewed}">
                <div class="sidebar-block recent-block">
                    <h3 class="sidebar-title">Bạn đã xem gần đây</h3>
                    <ul class="recent-list">
                        <c:forEach var="n" items="${recentViewed}">
                            <li>
                                <a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">
                                    <c:if test="${not empty n.image}">
                                        <img src="${pageContext.request.contextPath}/media/${n.image}" alt="${n.title}">
                                    </c:if>
                                    <span>${n.title}</span>
                                </a>
                            </li>
                        </c:forEach>
                    </ul>
                </div>
            </c:if>

            <!-- Đăng ký nhận tin -->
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
