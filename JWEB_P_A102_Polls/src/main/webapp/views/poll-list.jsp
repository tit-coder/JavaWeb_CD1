<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách Poll</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">Poll System</a>
    </div>
</nav>

<div class="container mt-5">
    <h1 class="mb-4">Danh sách các Poll đang hoạt động</h1>

    <c:if test="${empty polls}">
        <div class="alert alert-info">Hiện không có poll nào đang hoạt động.</div>
    </c:if>

    <c:forEach var="poll" items="${polls}">
        <div class="card mb-4 shadow-sm">
            <div class="card-body">
                <h4>${poll.title}</h4>
                <p>${poll.description}</p>
                <a href="${pageContext.request.contextPath}/poll-detail?id=${poll.pollId}"
                   class="btn btn-primary">Tham gia bình chọn</a>
            </div>
        </div>
    </c:forEach>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>