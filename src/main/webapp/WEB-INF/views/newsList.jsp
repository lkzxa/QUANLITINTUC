<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="layout/header.jsp"/>

<div class="container main-content">
    <div class="home-grid">
        <main class="main-col">
            <h2 class="page-title">
                <c:choose>
                    <c:when test="${not empty currentCategory}">
                        Tin tức: ${currentCategory.name}
                    </c:when>
                    <c:otherwise>Tất cả bản tin</c:otherwise>
                </c:choose>
            </h2>

            <c:choose>
                <c:when test="${empty newsList}">
                    <p class="empty-msg">Chưa có bản tin nào trong chuyên mục này.</p>
                </c:when>
                <c:otherwise>
                    <div class="news-list-style">
                        <c:forEach var="n" items="${newsList}">
                            <div class="news-list-item">
                                <c:if test="${not empty n.image}">
                                    <a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">
                                        <img src="${pageContext.request.contextPath}/media/${n.image}" alt="${n.title}">
                                    </a>
                                </c:if>
                                <div class="news-list-body">
                                    <span class="badge">${n.categoryName}</span>
                                    <h3><a href="${pageContext.request.contextPath}/chi-tiet?id=${n.id}">${n.title}</a></h3>
                                    <p>${n.summary}</p>
                                    <div class="news-meta">
                                        <span>✍ ${n.authorName}</span>
                                        <span>👁 ${n.viewCount}</span>
                                        <span><fmt:formatDate value="${n.postedDate}" pattern="dd/MM/yyyy HH:mm"/></span>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </c:otherwise>
            </c:choose>
        </main>

        <aside class="sidebar">
            <div class="sidebar-block">
                <h3 class="sidebar-title">Chuyên mục</h3>
                <ul class="cat-list">
                    <c:forEach var="cat" items="${categories}">
                        <li>
                            <a href="${pageContext.request.contextPath}/tin-tuc?categoryId=${cat.id}"
                               class="${currentCategory != null && currentCategory.id == cat.id ? 'active' : ''}">
                                ${cat.name}
                            </a>
                        </li>
                    </c:forEach>
                </ul>
            </div>
        </aside>
    </div>
</div>

<jsp:include page="layout/footer.jsp"/>
