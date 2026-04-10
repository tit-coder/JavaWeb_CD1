<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Search Screen</title>
    <style> table { border-collapse: collapse; width: 80%; } th, td { border: 1px solid #ccc; padding: 8px; } </style>
</head>
<body>
<h2>Search Person</h2>

<form action="${pageContext.request.contextPath}/search" method="get">
    First name: <input type="text" name="firstName" value="${param.firstName}">
    <button type="submit">Search</button>
    <a href="${pageContext.request.contextPath}/jsp/person.jsp" style="margin-left: 20px;">Back to Register</a>
</form>

<c:if test="${not empty list}">
    <table>
        <tr>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Telephone</th>
            <th>Email</th>
            <th>You are in</th>
            <th>Action</th>
        </tr>
        <c:forEach var="p" items="${list}">
            <tr>
                <td><a href="${pageContext.request.contextPath}/amend?id=${p.personalId}">${p.firstName}</a></td>
                <td>${p.lastName}</td>
                <td>${p.telephone}</td>
                <td>${p.email}</td>
                <td>${p.youAreIn}</td>
                <td><a href="${pageContext.request.contextPath}/amend?id=${p.personalId}">Amend</a></td>
            </tr>
        </c:forEach>
    </table>
</c:if>

</body>
</html>