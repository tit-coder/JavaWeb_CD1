<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${poll.title}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h1>${poll.title}</h1>
    <p class="lead">${poll.description}</p>

    <c:if test="${param.success == 'voted'}">
        <div class="alert alert-success">Cảm ơn bạn đã tham gia bình chọn!</div>
    </c:if>
    <c:if test="${param.error == 'already_voted'}">
        <div class="alert alert-warning">Bạn đã bình chọn cho poll này rồi!</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/vote" method="post">
        <input type="hidden" name="pollId" value="${poll.pollId}">

        <c:forEach var="question" items="${poll.questions}">
            <div class="card mb-4">
                <div class="card-header">
                    <strong>${question.content}</strong>
                    <c:if test="${question.required}"><span class="text-danger">*</span></c:if>
                </div>
                <div class="card-body">
                    <c:forEach var="answer" items="${question.answers}">
                        <div class="form-check mb-2">
                            <input class="form-check-input" type="${question.multiple ? 'checkbox' : 'radio'}"
                                   name="answerIds" value="${answer.answerId}" id="ans${answer.answerId}">
                            <label class="form-check-label" for="ans${answer.answerId}">
                                ${answer.content}
                            </label>
                        </div>
                    </c:forEach>
                </div>
            </div>
        </c:forEach>

        <button type="submit" class="btn btn-primary btn-lg">Gửi bình chọn</button>
    </form>

    <a href="${pageContext.request.contextPath}/polls" class="btn btn-secondary mt-3">← Quay lại danh sách</a>
</div>
</body>
</html>