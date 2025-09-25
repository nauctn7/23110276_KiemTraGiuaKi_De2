<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<h2>Chi tiết Sách</h2>

<div class="card mb-3 shadow-sm">
  <div class="row g-0">
    
    <!-- Ảnh bìa -->
    <div class="col-md-3 text-center p-2">
      <img src="${pageContext.request.contextPath}/uploads/${book.coverImage}"
           alt="${book.title}"
           class="img-fluid img-thumbnail"
           style="max-height:250px"/>
    </div>

    <!-- Thông tin sách -->
    <div class="col-md-9">
      <div class="card-body">
        <p><b>Tiêu đề:</b> ${book.title}</p>
        <p><b>Mã isbn:</b> ${book.isbn}</p>
        <p><b>Tác giả:</b> ${book.description}</p>
        <p><b>Publisher:</b> ${book.publisher}</p>
        <p><b>Publisher_date:</b> 
          <fmt:formatDate value="${book.publishDate}" pattern="dd/MM/yyyy"/>
        </p>
        <p><b>Quantity:</b> ${book.quantity}</p>
        <p><b>Reviews (10)</b></p>
      </div>
    </div>

  </div>
</div>

<!-- Reviews -->
<h3>Reviews</h3>
<ul class="list-group mb-3">
  <c:forEach var="r" items="${reviews}">
    <li class="list-group-item">
      <b>UserID:</b> ${r.userid} <br/>
      <b>Rating:</b> ${r.rating} ★ <br/>
      <i>${r.reviewText}</i>
    </li>
  </c:forEach>
</ul>

<!-- Form thêm review -->
<h4>Thêm review mới</h4>
<form method="post" action="${pageContext.request.contextPath}/book/detail">
  <input type="hidden" name="bookid" value="${book.bookid}"/>
  <!-- Tạm test với user id=1 -->
  <input type="hidden" name="userid" value="1"/>

  <div class="mb-2">
    <label for="rating">Điểm (1-5)</label>
    <input type="number" id="rating" name="rating" min="1" max="5"
           class="form-control" required/>
  </div>

  <div class="mb-2">
    <label for="review">Review</label>
    <textarea id="review" name="review" class="form-control" rows="3"></textarea>
  </div>

  <button type="submit" class="btn btn-success">Submit</button>
</form>
