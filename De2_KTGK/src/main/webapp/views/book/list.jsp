<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<h2 class="mb-4 text-center text-uppercase fw-bold text-success">
    📚 Danh sách Sách theo Tác giả
</h2>

<c:set var="prevAuthor" value="" />

<c:forEach var="row" items="${list}">
    <!-- Nếu đổi tác giả thì mở nhóm mới -->
    <c:if test="${row[7] ne prevAuthor}">
        <!-- Đóng nhóm cũ nếu có -->
        <c:if test="${not empty prevAuthor}">
            </div>
        </c:if>

        <!-- Header tác giả -->
        <div class="p-3 mb-3 border border-2 rounded bg-light shadow-sm">
            <h3 class="mb-3 text-primary fw-bold">
                👤 ${row[7]}
            </h3>
    </c:if>

    <!-- Card hiển thị sách -->
    <div class="card mb-3 shadow-sm">
        <div class="row g-0">
            <!-- Ảnh bìa -->
            <div class="col-md-3 text-center p-2">
                <img src="${pageContext.request.contextPath}/uploads/${row[6]}"
                     alt="${row[1]}"
                     class="img-fluid img-thumbnail"
                     style="max-height:200px"/>
            </div>

            <!-- Thông tin sách -->
            <div class="col-md-9">
                <div class="card-body">
                    <!-- Tiêu đề sách clickable -->
                    <h5 class="card-title fw-semibold">
                        <a href="${pageContext.request.contextPath}/book/detail?id=${row[0]}"
                           class="text-decoration-none text-primary">
                           ${row[1]}
                        </a>
                    </h5>

                    <p class="mb-1"><b>Mã ISBN:</b> ${row[2]}</p>
                    <p class="mb-1"><b>Publisher:</b> ${row[3]}</p>
                    <p class="mb-1"><b>Ngày xuất bản:</b>
                        <fmt:formatDate value="${row[4]}" pattern="dd/MM/yyyy"/>
                    </p>
                    <p class="mb-0"><b>Số lượng:</b> ${row[5]}</p>
                </div>
            </div>
        </div>
    </div>

    <!-- Cập nhật biến prevAuthor -->
    <c:set var="prevAuthor" value="${row[7]}" />
</c:forEach>

<!-- Đóng nhóm cuối -->
</div>
