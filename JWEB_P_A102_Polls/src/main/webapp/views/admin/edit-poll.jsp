<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chỉnh sửa Poll</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], textarea, select {
            width: 100%;
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        button {
            padding: 10px 20px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        button:hover { background-color: #45a049; }
        .back-link { margin-top: 20px; display: inline-block; }
    </style>
</head>
<body>
    <h1>Chỉnh sửa Poll</h1>

    <c:if test="${error != null}">
        <p style="color: red; font-weight: bold;">${error}</p>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/admin/edit">
        <input type="hidden" name="pollId" value="${poll.pollId}">

        <div class="form-group">
            <label for="title">Tiêu đề Poll:</label>
            <input type="text" id="title" name="title" value="${poll.title}" required>
        </div>

        <div class="form-group">
            <label for="description">Mô tả:</label>
            <textarea id="description" name="description" rows="5">${poll.description}</textarea>
        </div>

        <div class="form-group">
            <label for="status">Trạng thái:</label>
            <select id="status" name="status">
                <option value="1" ${poll.status == 1 ? 'selected' : ''}>Active (Đang hoạt động)</option>
                <option value="0" ${poll.status == 0 ? 'selected' : ''}>Inactive (Tạm dừng)</option>
            </select>
        </div>

        <button type="submit">Cập nhật Poll</button>
        <a href="${pageContext.request.contextPath}/admin/polls" class="back-link">← Quay lại danh sách Poll</a>
    </form>

    <hr>
    <p><strong>Lưu ý:</strong> Hiện tại chỉ chỉnh sửa thông tin cơ bản của Poll.
    Việc chỉnh sửa câu hỏi và đáp án sẽ được thực hiện ở phiên bản nâng cao sau.</p>

</body>
</html>