<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
</head>
<body>
    <h2>Đăng nhập Admin</h2>
    <c:if test="${error != null}">
        <p style="color:red">${error}</p>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/admin/login">
        Username: <input type="text" name="username" required><br><br>
        Password: <input type="password" name="password" required><br><br>
        <button type="submit">Đăng nhập</button>
    </form>
</body>
</html>