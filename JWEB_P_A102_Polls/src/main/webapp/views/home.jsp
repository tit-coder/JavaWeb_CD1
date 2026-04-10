<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Home - Poll Application</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home"><i class="fas fa-poll"></i> Poll System</a>
        <div class="navbar-nav ms-auto">
            <a class="nav-link" href="${pageContext.request.contextPath}/polls">Danh sách Poll</a>
            <button class="btn btn-light ms-3" data-bs-toggle="modal" data-bs-target="#loginModal">Đăng nhập Admin</button>
        </div>
    </div>
</nav>

<div class="container mt-5">
    <div class="row">
        <div class="col-lg-8 mx-auto text-center">
            <h1 class="display-4 fw-bold">Chào mừng đến với Hệ thống Bình chọn</h1>
            <p class="lead mt-3">Tham gia bình chọn các khảo sát thú vị hoặc quản lý poll nếu bạn là Admin.</p>
            <a href="${pageContext.request.contextPath}/polls" class="btn btn-primary btn-lg mt-4">
                <i class="fas fa-list"></i> Xem tất cả Poll đang diễn ra
            </a>
        </div>
    </div>

    <c:if test="${not empty activePolls}">
        <h2 class="mt-5 mb-4">Các poll đang hoạt động</h2>
        <div class="row">
            <c:forEach var="poll" items="${activePolls}">
                <div class="col-md-6 mb-4">
                    <div class="card h-100 shadow-sm">
                        <div class="card-body">
                            <h5 class="card-title">${poll.title}</h5>
                            <p class="card-text">${poll.description}</p>
                            <a href="${pageContext.request.contextPath}/poll-detail?id=${poll.pollId}"
                               class="btn btn-success">Tham gia bình chọn →</a>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </c:if>
</div>

<!-- Login Modal -->
<div class="modal fade" id="loginModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Đăng nhập Admin</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
            </div>
            <div class="modal-body">
                <c:if test="${error != null}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>
                <form method="post" action="${pageContext.request.contextPath}/admin/login">
                    <div class="mb-3">
                        <label class="form-label">Username</label>
                        <input type="text" name="username" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Password</label>
                        <input type="password" name="password" class="form-control" required>
                    </div>
                    <button type="submit" class="btn btn-primary w-100">Đăng nhập</button>
                </form>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
$(document).ready(function() {
    $('#loginForm').submit(function(e) {
        e.preventDefault();
        $.post($(this).attr('action'), $(this).serialize(), function(res) {
            if (res.includes("admin/polls")) {
                window.location.href = "${pageContext.request.contextPath}/admin/polls";
            } else {
                $('#loginError').removeClass('d-none').text("Sai username hoặc password!");
            }
        });
    });
});
</script>
</body>
</html>