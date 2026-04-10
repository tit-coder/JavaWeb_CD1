<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý Poll - Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1>Quản lý Poll</h1>
        <div>
            <a href="${pageContext.request.contextPath}/admin/create" class="btn btn-success">+ Tạo Poll Mới</a>
            <a href="${pageContext.request.contextPath}/admin/logout" class="btn btn-outline-danger">Đăng xuất</a>
        </div>
    </div>

    <c:if test="${param.success != null}">
        <div class="alert alert-success">Thao tác thành công!</div>
    </c:if>

    <table class="table table-bordered table-hover">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Tiêu đề</th>
                <th>Mô tả</th>
                <th>Trạng thái</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="poll" items="${polls}">
                <tr>
                    <td>${poll.pollId}</td>
                    <td>${poll.title}</td>
                    <td>${poll.description}</td>
                    <td>
                        <span class="badge ${poll.status == 1 ? 'bg-success' : 'bg-secondary'}">
                            ${poll.status == 1 ? 'Active' : 'Inactive'}
                        </span>
                    </td>
                    <td>
                        <a href="${pageContext.request.contextPath}/admin/edit?id=${poll.pollId}"
                           class="btn btn-sm btn-warning">Sửa</a>
                        <a href="${pageContext.request.contextPath}/admin/delete?id=${poll.pollId}"
                           class="btn btn-sm btn-danger"
                           onclick="return confirm('Xóa poll này?')">Xóa</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>