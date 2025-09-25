<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h2>Thống kê: Tổng số tác giả theo sách</h2>

<table class="table table-bordered">
  <thead>
    <tr>
      <th>Mã sách</th>
      <th>Tên sách</th>
      <th>Số tác giả</th>
    </tr>
  </thead>
  <tbody>
    <c:forEach var="row" items="${stats}">
      <tr>
        <td>${row[0]}</td>
        <td>${row[1]}</td>
        <td>${row[2]}</td>
      </tr>
    </c:forEach>
  </tbody>
</table>
