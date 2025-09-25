<%@ page contentType="text/html; charset=UTF-8" %>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
  <div class="container">
    <a class="navbar-brand" href="${pageContext.request.contextPath}/home/admin">Admin Panel</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navAdmin">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navAdmin">
      <ul class="navbar-nav ms-auto">
        <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/home/admin">Trang Chủ</a></li>
        <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/books">Sản phẩm</a></li>
        <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/login">Đăng nhập</a></li>
        <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin/books">Trang quản trị</a></li>
      </ul>
    </div>
  </div>
</nav>
