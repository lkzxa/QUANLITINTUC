<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="../layout/header.jsp"/>

<div class="admin-page-header">
    <h2>${not empty news ? 'Sửa bản tin' : 'Thêm bản tin mới'}</h2>
    <a href="${pageContext.request.contextPath}/admin/tin-tuc" class="btn-sm">← Quay lại</a>
</div>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>

<form action="${pageContext.request.contextPath}/admin/tin-tuc" method="post"
      enctype="multipart/form-data" class="admin-form">
    <input type="hidden" name="action" value="${not empty news ? 'edit' : 'add'}">
    <c:if test="${not empty news}">
        <input type="hidden" name="id" value="${news.id}">
        <input type="hidden" name="existingImage" value="${news.image}">
    </c:if>

    <div class="form-group">
        <label>Tiêu đề <span class="required">*</span></label>
        <input type="text" name="title" class="form-control"
               value="${not empty news ? news.title : ''}" required placeholder="Nhập tiêu đề bản tin">
    </div>

    <div class="form-row">
        <div class="form-group half">
            <label>Loại tin <span class="required">*</span></label>
            <select name="categoryId" class="form-control" required>
                <option value="">-- Chọn loại tin --</option>
                <c:forEach var="cat" items="${categories}">
                    <option value="${cat.id}"
                        ${not empty news && news.categoryId == cat.id ? 'selected' : ''}>
                        ${cat.name}
                    </option>
                </c:forEach>
            </select>
        </div>
        <div class="form-group half">
            <label>Hiển thị Trang nhất</label>
            <div class="checkbox-group">
                <input type="checkbox" name="home" value="1" id="chkHome"
                    ${not empty news && news.home ? 'checked' : ''}>
                <label for="chkHome">Đặt làm tin trang nhất</label>
            </div>
        </div>
    </div>

    <div class="form-group">
        <label>Nội dung</label>
        <textarea name="content" class="form-control" rows="12"
                  placeholder="Nhập nội dung bản tin...">${not empty news ? news.content : ''}</textarea>
    </div>

    <div class="form-group">
        <label>Hình ảnh / Video</label>
        <input type="file" name="imageFile" class="form-control"
               accept=".jpg,.jpeg,.png,.gif,.mp4">
        <small class="form-hint">Cho phép: JPG, PNG, GIF, MP4. Tối đa 10MB.</small>
        <c:if test="${not empty news && not empty news.image}">
            <div class="current-image">
                <span>Ảnh hiện tại: </span>
                <img src="${pageContext.request.contextPath}/media/${news.image}"
                     alt="Current" style="max-height:100px;">
            </div>
        </c:if>
    </div>

    <div class="form-actions">
        <button type="submit" class="btn-primary">
            ${not empty news ? 'Cập nhật' : 'Thêm bản tin'}
        </button>
        <a href="${pageContext.request.contextPath}/admin/tin-tuc" class="btn-secondary">Hủy</a>
    </div>
</form>

<jsp:include page="../layout/footer.jsp"/>
