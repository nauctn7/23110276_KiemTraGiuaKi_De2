<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h2>Đăng nhập</h2>
<form method="post" action="${pageContext.request.contextPath}/login">
  <c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
  </c:if>
  <div class="mb-3">
    <label>Email</label>
    <input type="email" name="email" class="form-control" required>
  </div>
  <div class="mb-3">
    <label>Mật khẩu</label>
    <input type="password" name="passwd" class="form-control" required>
  </div>
  <button type="submit" class="btn btn-primary">Đăng nhập</button>
  <a href="${pageContext.request.contextPath}/register" class="btn btn-link">Đăng ký</a>
</form>
