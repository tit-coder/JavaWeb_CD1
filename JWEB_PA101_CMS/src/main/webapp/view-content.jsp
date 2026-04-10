<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Contents - FSOFT CMS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
    <style>
        body { background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%); }
        .navbar { background: linear-gradient(90deg, #0d6efd, #0a58ca) !important; }
        .table th { background-color: #0d6efd; color: white; }
    </style>
</head>
<body>
    <!-- Navbar giống add-content.jsp -->
    <nav class="navbar navbar-expand-lg navbar-dark">
        <div class="container">
            <a class="navbar-brand fw-bold" href="view-content.jsp"><i class="fas fa-newspaper"></i> FSOFT CMS</a>
            <div class="navbar-nav ms-auto">
                <a class="nav-link active" href="view-content.jsp"><i class="fas fa-home"></i> Home</a>
                <a class="nav-link" href="add-content.jsp"><i class="fas fa-plus"></i> Add Content</a>
                <a class="nav-link" href="edit-profile.jsp"><i class="fas fa-user-edit"></i> Profile</a>
                <a class="nav-link text-danger" href="logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
            </div>
        </div>
    </nav>

    <div class="container mt-5">
        <h2 class="mb-4"><i class="fas fa-list"></i> All Contents</h2>
        <div class="card shadow">
            <div class="card-body">
                <table class="table table-hover table-striped" id="contentTable">
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Title</th>
                            <th>Brief</th>
                            <th>Created Date</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody></tbody>
                </table>
            </div>
        </div>
    </div>

    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
 <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script>
$(document).ready(function() {
    $.ajax({
        url: "ContentServlet",
        type: "GET",
        dataType: "json",
        success: function(data) {
            console.log("Dữ liệu JSON nhận được:", data);

            let rows = "";
            $.each(data, function(index, item) {
                // Cách viết an toàn nhất - không dùng template literal phức tạp
                rows += "<tr>";
                rows += "<td>" + (index + 1) + "</td>";
                rows += "<td>" + (item.title || item.Title || "Không có tiêu đề") + "</td>";
                rows += "<td>" + (item.brief || item.Brief || "Không có mô tả") + "</td>";
                rows += "<td>" + (item.createdDate || item.CreatedDate || "N/A") + "</td>";
                rows += "<td><button class='btn btn-sm btn-primary'>View</button></td>";
                rows += "</tr>";
            });

            if (rows === "") {
                rows = "<tr><td colspan='5' class='text-center'>Chưa có nội dung nào</td></tr>";
            }

            $("#contentTable tbody").html(rows);
        },
        error: function(xhr) {
            console.error("Lỗi:", xhr.responseText);
            alert("Không thể tải dữ liệu!");
        }
    });
});
</script>
</body>
</html>