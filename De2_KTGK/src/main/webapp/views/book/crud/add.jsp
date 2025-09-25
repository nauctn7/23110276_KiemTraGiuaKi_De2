<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h2>Thêm sách</h2>
<form method="post" action="${pageContext.request.contextPath}/admin/books">
  <input type="hidden" name="action" value="add"/>

  ISBN:
  <input type="number" name="isbn" class="form-control"/><br/>

  Title:
  <input type="text" name="title" class="form-control"/><br/>

  Publisher:
  <input type="text" name="publisher" class="form-control"/><br/>

  <!-- Giá -->
  <label for="price">Price</label>
  <input type="text" id="price" name="price" class="form-control"
         placeholder="Ví dụ: 10.00 hoặc 12.00"/>
  <small class="form-text text-muted">
      💡 Nhập số thập phân với 2 chữ số sau dấu chấm, ví dụ: <b>10.00</b>, <b>12.50</b>
  </small>
  <br/>

  Description:
  <textarea name="description" class="form-control"></textarea><br/>

  Publish Date:
  <input type="date" name="publish_date" class="form-control"/><br/>

  Cover Image:
  <input type="text" name="cover_image" class="form-control"/><br/>

  Quantity:
  <input type="number" name="quantity" class="form-control"/><br/>

  <div class="mb-2">
    <label for="authorId">Tác giả</label>
    <select name="authorId" class="form-control" required>
      <c:forEach var="a" items="${authors}">
        <option value="${a.authorId}">${a.authorName}</option>
      </c:forEach>
    </select>
  </div>

  <button type="submit" class="btn btn-success">Lưu</button>
</form>
