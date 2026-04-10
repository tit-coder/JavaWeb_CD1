<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Profile - FSOFT CMS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
    <style>
        body { background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%); }
        .navbar { background: linear-gradient(90deg, #0d6efd, #0a58ca) !important; }
    </style>
</head>
<body>
    <!-- Navbar giống trên -->
    <nav class="navbar navbar-expand-lg navbar-dark">
        <div class="container">
            <a class="navbar-brand fw-bold" href="view-content.jsp"><i class="fas fa-newspaper"></i> FSOFT CMS</a>
            <div class="navbar-nav ms-auto">
                <a class="nav-link" href="view-content.jsp"><i class="fas fa-home"></i> Home</a>
                <a class="nav-link" href="add-content.jsp"><i class="fas fa-plus"></i> Add Content</a>
                <a class="nav-link active" href="edit-profile.jsp"><i class="fas fa-user-edit"></i> Profile</a>
                <a class="nav-link text-danger" href="logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
            </div>
        </div>
    </nav>

    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-lg-8">
                <div class="card shadow">
                    <div class="card-header bg-info text-white">
                        <h4 class="mb-0"><i class="fas fa-user-edit"></i> Edit Profile</h4>
                    </div>
                    <div class="card-body">
                        <!-- Bạn cần viết UpdateProfileServlet để xử lý POST -->
                       <form action="updateProfile" method="POST">
                           <div class="row">
                               <div class="col-md-6 mb-3">
                                   <label class="form-label">First Name</label>
                                   <input type="text" name="firstname" class="form-control"
                                          value="${sessionScope.USER.firstname}">
                               </div>
                               <div class="col-md-6 mb-3">
                                   <label class="form-label">Last Name</label>
                                   <input type="text" name="lastname" class="form-control"
                                          value="${sessionScope.USER.lastname}">
                               </div>
                           </div>

                           <div class="mb-3">
                               <label class="form-label">Email (không thể thay đổi)</label>
                               <input type="email" class="form-control"
                                      value="${sessionScope.USER.email}" readonly>
                           </div>

                           <div class="mb-3">
                               <label class="form-label">Phone</label>
                               <input type="text" name="phone" class="form-control"
                                      value="${sessionScope.USER.phone}">
                           </div>

                           <div class="mb-3">
                               <label class="form-label">Description</label>
                               <textarea name="description" class="form-control" rows="4">${sessionScope.USER.description}</textarea>
                           </div>

                           <div class="d-grid">
                               <button type="submit" class="btn btn-success btn-lg">Cập nhật Profile</button>
                           </div>
                       </form>

                       <!-- Hiển thị thông báo -->
                       <% if (request.getAttribute("message") != null) { %>
                           <div class="alert alert-success mt-3">
                               <%= request.getAttribute("message") %>
                           </div>
                       <% } %>
                       <% if (request.getAttribute("error") != null) { %>
                           <div class="alert alert-danger mt-3">
                               <%= request.getAttribute("error") %>
                           </div>
                       <% } %>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>