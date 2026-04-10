<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Tạo Poll Mới - Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .question-block { border: 1px solid #ddd; padding: 15px; margin-bottom: 15px; border-radius: 8px; background: #f9f9f9; }
        .answer-input { margin-bottom: 8px; }
    </style>
</head>
<body class="bg-light">
<div class="container mt-5">
    <h1 class="mb-4">Tạo Poll Mới</h1>

    <c:if test="${error != null}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <form id="createPollForm" method="post" action="${pageContext.request.contextPath}/admin/create">
        <div class="mb-3">
            <label class="form-label">Tiêu đề Poll</label>
            <input type="text" name="title" class="form-control" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Mô tả</label>
            <textarea name="description" class="form-control" rows="3"></textarea>
        </div>
        <div class="mb-3">
            <label class="form-label">Trạng thái</label>
            <select name="status" class="form-select">
                <option value="1">Active</option>
                <option value="0">Inactive</option>
            </select>
        </div>

        <h4>Questions</h4>
        <div id="questionsContainer"></div>

        <button type="button" id="addQuestionBtn" class="btn btn-primary mb-3">+ Thêm Question</button>
        <button type="submit" class="btn btn-success">Tạo Poll</button>
    </form>
</div>

<script>
let questionCount = 0;

$("#addQuestionBtn").click(function() {
    let html = `
        <div class="question-block" id="qblock_${questionCount}">
            <div class="mb-2">
                <input type="text" name="question_${questionCount}" class="form-control" placeholder="Nội dung câu hỏi" required>
            </div>
            <div class="form-check form-check-inline">
                <input class="form-check-input" type="checkbox" name="is_multiple_${questionCount}" id="multi_${questionCount}">
                <label class="form-check-label" for="multi_${questionCount}">Multiple choice</label>
            </div>
            <div class="form-check form-check-inline">
                <input class="form-check-input" type="checkbox" name="is_required_${questionCount}" checked>
                <label class="form-check-label">Required</label>
            </div>

            <div id="answers_${questionCount}" class="mt-3"></div>
            <button type="button" class="btn btn-sm btn-outline-primary mt-2" onclick="addAnswer(${questionCount})">+ Thêm Answer</button>
            <button type="button" class="btn btn-sm btn-outline-danger mt-2" onclick="deleteQuestion(${questionCount})">Xóa Question</button>
            <hr>
        </div>`;
    $("#questionsContainer").append(html);
    questionCount++;
});

function addAnswer(qIndex) {
    let count = $("#answers_" + qIndex + " .answer-input").length;
    let ansHtml = `<div class="answer-input">
        <input type="text" name="answer_${qIndex}_${count}" class="form-control" placeholder="Nội dung đáp án" required>
    </div>`;
    $("#answers_" + qIndex).append(ansHtml);
}

function deleteQuestion(qIndex) {
    $("#qblock_" + qIndex).remove();
}

// Ajax delete question (nếu dùng ở trang list/edit)
$(document).on('click', '.delete-q-btn', function() {
    if (confirm('Bạn chắc chắn muốn xóa question này?')) {
        let qId = $(this).data('id');
        $.post('${pageContext.request.contextPath}/admin/delete-question', {questionId: qId}, function(res) {
            if (res.success) location.reload();
            else alert('Xóa thất bại!');
        }, 'json');
    }
});
</script>
</body>
</html>