<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<title>Quản lý User</title>

<style>
    .container {
        max-width: 1200px;
        margin: 0 auto;
        background: white;
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    }
    h1 {
        color: #333;
        text-align: center;
        margin-bottom: 30px;
    }
    .actions {
        margin-bottom: 20px;
        text-align: right;
    }
    .btn {
        padding: 10px 20px;
        background: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 4px;
        margin-left: 10px;
        border: none;
        cursor: pointer;
    }
    .btn:hover {
        background: #0056b3;
    }
    .btn-danger {
        background: #dc3545;
    }
    .btn-danger:hover {
        background: #c82333;
    }
    .btn-warning {
        background: #ffc107;
        color: #212529;
    }
    .btn-warning:hover {
        background: #e0a800;
    }
    .btn-success {
        background: #28a745;
    }
    .btn-success:hover {
        background: #218838;
    }
    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 20px;
    }
    th, td {
        padding: 12px;
        text-align: left;
        border-bottom: 1px solid #ddd;
    }
    th {
        background-color: #f8f9fa;
        font-weight: bold;
    }
    tr:hover {
        background-color: #f5f5f5;
    }
    .empty-message {
        text-align: center;
        padding: 40px;
        color: #666;
    }
    .error-message {
        background: #f8d7da;
        color: #721c24;
        padding: 15px;
        border-radius: 4px;
        margin-bottom: 20px;
        border: 1px solid #f5c6cb;
    }
    .back-link {
        color: #007bff;
        text-decoration: none;
        margin-bottom: 20px;
        display: inline-block;
    }
    .back-link:hover {
        text-decoration: underline;
    }
    .role-badge {
        padding: 4px 8px;
        border-radius: 12px;
        font-size: 12px;
        font-weight: bold;
    }
    .role-admin {
        background: #dc3545;
        color: white;
    }
    .role-manager {
        background: #ffc107;
        color: #212529;
    }
    .role-user {
        background: #28a745;
        color: white;
    }
    .avatar {
        width: 40px;
        height: 40px;
        border-radius: 50%;
        object-fit: cover;
    }
</style>

<div class="container">
        <h1>Quản lý User</h1>
        
        <a href="${pageContext.request.contextPath}/home" class="back-link">← Quay lại trang chủ</a>
        
        <div class="actions">
            <a href="${pageContext.request.contextPath}/admin/user/add" class="btn btn-success">➕ Thêm User</a>
        </div>

        <c:if test="${not empty error}">
            <div class="error-message">
                <strong>Lỗi:</strong> ${error}
            </div>
        </c:if>

        <c:choose>
            <c:when test="${not empty userList}">
                <table>
                    <thead>
                        <tr>
                            <th>STT</th>
                            <th>Avatar</th>
                            <th>Tên đăng nhập</th>
                            <th>Họ tên</th>
                            <th>Email</th>
                            <th>Số điện thoại</th>
                            <th>Vai trò</th>
                            <th>Ngày tạo</th>
                            <th>Thao tác</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${userList}" var="user" varStatus="STT">
                            <tr>
                                <td>${STT.index + 1}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${not empty user.avatar}">
                                            <img src="${user.avatar}" alt="Avatar" class="avatar">
                                        </c:when>
                                        <c:otherwise>
                                            <div class="avatar" style="background: #007bff; color: white; display: flex; align-items: center; justify-content: center; font-weight: bold;">
                                                ${user.username.charAt(0)}
                                            </div>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td><strong>${user.username}</strong></td>
                                <td>${user.fullName != null ? user.fullName : 'Chưa cập nhật'}</td>
                                <td>${user.email}</td>
                                <td>${user.phone != null ? user.phone : 'Chưa cập nhật'}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${user.roleId == 1}">
                                            <span class="role-badge role-admin">Admin</span>
                                        </c:when>
                                        <c:when test="${user.roleId == 2}">
                                            <span class="role-badge role-manager">Manager</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="role-badge role-user">User</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>${user.createdAt}</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/admin/user/edit?id=${user.id}" class="btn btn-warning">✏️ Sửa</a>
                                    <c:if test="${user.id != currentUser.id}">
                                        <a href="${pageContext.request.contextPath}/admin/user/delete?id=${user.id}" 
                                           class="btn btn-danger" 
                                           onclick="return confirm('Bạn có chắc chắn muốn xóa user này?')">🗑️ Xóa</a>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div class="empty-message">
                    <h3>Chưa có user nào</h3>
                    <p>Hệ thống chưa có user nào. Hãy bắt đầu bằng cách tạo user đầu tiên!</p>
                    <a href="${pageContext.request.contextPath}/admin/user/add" class="btn btn-success">Tạo User đầu tiên</a>
                </div>
            </c:otherwise>
        </c:choose>
</div>
