<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<h2>Đăng ký</h2>
<form method="post" action="${pageContext.request.contextPath}/register">
  <div class="mb-3">
    <label>Email</label>
    <input type="email" name="email" class="form-control" required>
  </div>
  <div class="mb-3">
    <label>Họ tên</label>
    <input type="text" name="fullname" class="form-control" required>
  </div>
  <div class="mb-3">
    <label>Mật khẩu</label>
    <input type="password" name="passwd" class="form-control" required>
  </div>
  <button type="submit" class="btn btn-success">Đăng ký</button>
</form>
