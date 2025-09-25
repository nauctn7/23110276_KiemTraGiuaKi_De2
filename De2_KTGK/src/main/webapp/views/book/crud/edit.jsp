<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<h2>Sửa sách</h2>
<form method="post" action="${pageContext.request.contextPath}/admin/books">
  <input type="hidden" name="action" value="edit"/>
  <input type="hidden" name="bookid" value="${book.bookid}"/>
  ISBN: <input type="number" name="isbn" value="${book.isbn}" class="form-control"/><br/>
  Title: <input type="text" name="title" value="${book.title}" class="form-control"/><br/>
  Publisher: <input type="text" name="publisher" value="${book.publisher}" class="form-control"/><br/>
  Price: <input type="text" name="price" value="${book.price}" class="form-control"/><br/>
  Description: <textarea name="description" class="form-control">${book.description}</textarea><br/>
  Publish Date: <input type="date" name="publish_date" value="${book.publishDate}" class="form-control"/><br/>
  Cover Image: <input type="text" name="cover_image" value="${book.coverImage}" class="form-control"/><br/>
  Quantity: <input type="number" name="quantity" value="${book.quantity}" class="form-control"/><br/>
  <button type="submit" class="btn btn-primary">Cập nhật</button>
</form>
