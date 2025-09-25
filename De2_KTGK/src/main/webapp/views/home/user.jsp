<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Home</title>
</head>
<body>
    <h2>Đây là trang Home dành cho User - hãy đánh giá sản phẩm</h2>

    <!-- Thông báo đánh giá -->
    <p style="color:red; font-weight:bold;">
        ⚠ Khi bạn đã đánh giá thì <u>không được</u> đánh giá lại.
    </p>

    <!-- Có thể thêm liên kết hoặc nút điều hướng -->
    <p>
        <a href="${pageContext.request.contextPath}/home/index">Đăng xuất</a>
    </p>
</body>
</html>
