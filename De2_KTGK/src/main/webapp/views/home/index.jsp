<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<h3 class="text-primary">📚 Trang chủ BookStore</h3>
<p>Nội dung test layout Web (header + footer).</p>

<hr/>

<h4 class="mt-3">🔑 Hướng dẫn đăng nhập</h4>
<p>
    Để sử dụng hệ thống, vui lòng truy cập vào trang
    <a href="${pageContext.request.contextPath}/login" class="text-decoration-none fw-bold">
        Đăng nhập
    </a>
    và nhập thông tin tài khoản phù hợp:
</p>

<ul>
    <li>
        <b>User</b>: <code>user1@example.com</code> / <code>123456</code>  
        <span class="text-muted">(xem danh sách sách, đánh giá...)</span>
    </li>
    <li>
        <b>Admin</b>: <code>admin@example.com</code> / <code>admin123</code>  
        <span class="text-muted">(xem danh sách sách, quản lý sách,...)</span>
    </li>
</ul>

<p class="mt-2 text-muted">
    Khi đăng nhập, bạn mới có thể đánh giá
</p>
