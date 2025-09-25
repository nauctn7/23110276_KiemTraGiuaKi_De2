<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h2>Quản lý Sách</h2>
<a href="${pageContext.request.contextPath}/admin/books?action=add" class="btn btn-success mb-2">Thêm sách</a>

<table class="table table-bordered">
  <thead>
    <tr>
      <th>ID</th><th>Title</th><th>ISBN</th><th>Publisher</th><th>Quantity</th><th>Action</th>
    </tr>
  </thead>
  <tbody>
    <c:forEach var="b" items="${list}">
      <tr>
        <td>${b.bookid}</td>
        <td>${b.title}</td>
        <td>${b.isbn}</td>
        <td>${b.publisher}</td>
        <td>${b.quantity}</td>
        <td>
          <!-- Nút sửa -->
          <a href="${pageContext.request.contextPath}/admin/books?action=edit&id=${b.bookid}" 
             class="btn btn-primary btn-sm">Sửa</a>
          
          <!-- Form xóa với confirm -->
          <form method="post" action="${pageContext.request.contextPath}/admin/books" style="display:inline"
                onsubmit="return confirm('Bạn có chắc chắn muốn xóa sách này không?');">
            <input type="hidden" name="action" value="delete"/>
            <input type="hidden" name="id" value="${b.bookid}"/>
            <button type="submit" class="btn btn-danger btn-sm">Xóa</button>
          </form>
        </td>
      </tr>
    </c:forEach>
  </tbody>
</table>

<!-- Chọn số phân trang -->
<form method="get" action="${pageContext.request.contextPath}/admin/books" class="mb-3">
  <label for="size">Số dòng mỗi trang:</label>
  <select name="size" id="size" onchange="this.form.submit()">
    <option value="5" ${size==5?'selected':''}>5</option>
    <option value="10" ${size==10?'selected':''}>10</option>
    <option value="20" ${size==20?'selected':''}>20</option>
  </select>
  <input type="hidden" name="page" value="1"/>
</form>

<!-- Phân trang -->
<nav>
  <ul class="pagination">
    <c:forEach begin="1" end="${totalPages}" var="i">
      <li class="page-item ${i==page?'active':''}">
        <a class="page-link" href="${pageContext.request.contextPath}/admin/books?page=${i}&size=${size}">${i}</a>
      </li>
    </c:forEach>
  </ul>
</nav>
