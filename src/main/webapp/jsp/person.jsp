<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Person Information</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        table { width: 600px; }
        td { padding: 8px 5px; vertical-align: top; }
        input[type="text"], textarea { width: 350px; padding: 5px; }
        .error { color: red; font-size: 14px; margin-left: 10px; }
        .required { color: red; }
    </style>
</head>
<body>

<h2>Person Information</h2>

<form id="personForm" action="${pageContext.request.contextPath}/person" method="post">
<table>
    <tr>
        <td>First name: <span class="required">*</span></td>
        <td><input type="text" name="firstName" id="firstName" value="${param.firstName}"></td>
    </tr>
    <tr>
        <td>Last name: <span class="required">*</span></td>
        <td><input type="text" name="lastName" id="lastName" value="${param.lastName}"></td>
    </tr>
    <tr>
        <td>Telephone:</td>
        <td><input type="text" name="telephone" id="telephone" value="${param.telephone}"></td>
    </tr>
    <tr>
        <td>Email:</td>
        <td><input type="text" name="email" id="email" value="${param.email}"></td>
    </tr>
    <tr>
        <td>You are in: <span class="required">*</span></td>
        <td><input type="text" name="youAreIn" id="youAreIn" value="${param.youAreIn}"></td>
    </tr>
    <tr>
        <td>Hobbies:</td>
        <td><input type="text" name="hobbies" id="hobbies" value="${param.hobbies}"></td>
    </tr>
    <tr>
        <td>Description:</td>
        <td><textarea name="description" id="description" rows="5">${param.description}</textarea></td>
    </tr>
    <tr>
        <td colspan="2" style="text-align: left; padding-top: 15px;">
            <input type="button" id="registerBtn" value="Register" style="padding: 8px 20px; font-size: 16px;">
        </td>
    </tr>
</table>
</form>

<br>
<a href="#" id="helpLink">Help to register</a>
<div id="helpContent" style="margin-top: 20px;"></div>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script>
$(document).ready(function() {
    $("#registerBtn").click(function() {
        // Xóa hết lỗi cũ
        $(".error").remove();

        var firstName = $("#firstName").val().trim();
        var lastName  = $("#lastName").val().trim();
        var telephone = $("#telephone").val().trim();
        var email     = $("#email").val().trim();
        var youAreIn  = $("#youAreIn").val().trim();

        var isValid = true;

        // First name: bắt buộc, chỉ chữ, max 20
        if (!firstName) {
            $("#firstName").after('<span class="error">First name is mandatory</span>');
            isValid = false;
        } else if (!/^[a-zA-Z\s]+$/.test(firstName) || firstName.length > 20) {
            $("#firstName").after('<span class="error">First name must be characters and not contain number (max 20)</span>');
            isValid = false;
        }

        // Last name: bắt buộc, chỉ chữ, max 20
        if (!lastName) {
            $("#lastName").after('<span class="error">Last name is mandatory</span>');
            isValid = false;
        } else if (!/^[a-zA-Z\s]+$/.test(lastName) || lastName.length > 20) {
            $("#lastName").after('<span class="error">Last name must be characters and not contain number (max 20)</span>');
            isValid = false;
        }

        // Telephone: không bắt buộc, chỉ số, max 11
        if (telephone && (!/^\d+$/.test(telephone) || telephone.length > 11)) {
            $("#telephone").after('<span class="error">Telephone must be number and max 11 digits</span>');
            isValid = false;
        }

        // Email: không bắt buộc, đúng định dạng
        if (email && !/^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/.test(email)) {
            $("#email").after('<span class="error">Email must be in format: example@domain.com</span>');
            isValid = false;
        }

        // You are in: bắt buộc
        if (!youAreIn) {
            $("#youAreIn").after('<span class="error">You are in is mandatory</span>');
            isValid = false;
        }

        if (isValid) {
            $("#personForm").submit();   // Gửi form nếu hợp lệ
        }
    });

    // Help to register - Ajax
    $("#helpLink").click(function(e) {
        e.preventDefault();
        $.get("${pageContext.request.contextPath}/help.jsp", function(data) {
            $("#helpContent").html(data);
        });
    });
});
</script>

</body>
</html>