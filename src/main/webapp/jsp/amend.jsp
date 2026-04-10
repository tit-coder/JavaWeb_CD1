<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Amend Person</title></head>
<body>
<h2>Amend Person Information</h2>

<form action="${pageContext.request.contextPath}/amend" method="post">
    <input type="hidden" name="id" value="${person.personalId}">

    <table>
        <tr><td>First name:</td><td><input type="text" name="firstName" value="${person.firstName}"></td></tr>
        <tr><td>Last name:</td><td><input type="text" name="lastName" value="${person.lastName}"></td></tr>
        <tr><td>Telephone:</td><td><input type="text" name="telephone" value="${person.telephone}"></td></tr>
        <tr><td>Email:</td><td><input type="text" name="email" value="${person.email}"></td></tr>
        <tr><td>You are in:</td><td><input type="text" name="youAreIn" value="${person.youAreIn}"></td></tr>
        <tr><td>Hobbies:</td><td><input type="text" name="hobbies" value="${person.hobbies}"></td></tr>
        <tr><td>Description:</td><td><textarea name="description" rows="4">${person.description}</textarea></td></tr>
    </table>

    <br>
    <button type="submit" name="action" value="save">Save</button>
    <button type="submit" name="action" value="delete" onclick="return confirm('Are you sure to delete?')">Delete</button>
    <button type="button" onclick="window.location.href='${pageContext.request.contextPath}/search'">Cancel</button>
</form>
</body>
</html>