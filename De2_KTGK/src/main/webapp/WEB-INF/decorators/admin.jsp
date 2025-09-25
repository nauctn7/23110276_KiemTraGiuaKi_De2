<%@ page contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Admin</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <sitemesh:write property="head"/>
</head>
<body>
  <%@ include file="/commons/admin/admin_header.jsp" %>

  <main class="container my-3">
    <sitemesh:write property="body"/>
  </main>

  <%@ include file="/commons/web/footer.jsp" %>
</body>
</html>
