<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<title>Sửa User</title>

<style>
    .container {
        max-width: 600px;
        margin: 0 auto;
        background: white;
        padding: 30px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    }
    h1 {
        color: #333;
        text-align: center;
        margin-bottom: 30px;
    }
    .form-group {
        margin-bottom: 20px;
    }
    label {
        display: block;
        margin-bottom: 5px;
        font-weight: bold;
        color: #333;
    }
    input[type="text"], input[type="email"], input[type="password"], select {
        width: 100%;
        padding: 10px;
        border: 1px solid #ddd;
        border-radius: 4px;
        font-size: 16px;
        box-sizing: border-box;
    }
    input[type="text"]:focus, input[type="email"]:focus, input[type="password"]:focus, select:focus {
        outline: none;
        border-color: #007bff;
        box-shadow: 0 0 0 2px rgba(0,123,255,0.25);
    }
    .btn {
        padding: 12px 24px;
        background: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 4px;
        border: none;
        cursor: pointer;
        font-size: 16px;
        margin-right: 10px;
    }
    .btn:hover {
        background: #0056b3;
    }
    .btn-secondary {
        background: #6c757d;
    }
    .btn-secondary:hover {
        background: #545b62;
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
    .form-actions {
        text-align: center;
        margin-top: 30px;
    }
    .required {
        color: red;
    }
</style>

<div class="container">
    <h1>Sửa User</h1>
    
    <a href="${pageContext.request.contextPath}/admin/user/list" class="back-link">← Quay lại danh sách</a>
    
    <c:if test="${not empty error}">
        <div class="error-message">
            <strong>Lỗi:</strong> ${error}
        </div>
    </c:if>
    
    <form method="post" action="${pageContext.request.contextPath}/admin/user/edit">
        <input type="hidden" name="id" value="${user.id}">
        
        <div class="form-group">
            <label for="username">Tên đăng nhập <span class="required">*</span></label>
            <input type="text" id="username" name="username" required 
                   value="${user.username}" placeholder="Nhập tên đăng nhập">
        </div>
        
        <div class="form-group">
            <label for="password">Mật khẩu <span class="required">*</span></label>
            <input type="password" id="password" name="password" required 
                   value="${user.password}" placeholder="Nhập mật khẩu">
        </div>
        
        <div class="form-group">
            <label for="email">Email <span class="required">*</span></label>
            <input type="email" id="email" name="email" required 
                   value="${user.email}" placeholder="Nhập email">
        </div>
        
        <div class="form-group">
            <label for="fullName">Họ và tên</label>
            <input type="text" id="fullName" name="fullName" 
                   value="${user.fullName}" placeholder="Nhập họ và tên">
        </div>
        
        <div class="form-group">
            <label for="phone">Số điện thoại</label>
            <input type="text" id="phone" name="phone" 
                   value="${user.phone}" placeholder="Nhập số điện thoại">
        </div>
        
        <div class="form-group">
            <label for="roleId">Vai trò</label>
            <select id="roleId" name="roleId">
                <option value="3" ${user.roleId == 3 ? 'selected' : ''}>User</option>
                <option value="2" ${user.roleId == 2 ? 'selected' : ''}>Manager</option>
                <option value="1" ${user.roleId == 1 ? 'selected' : ''}>Admin</option>
            </select>
        </div>
        
        <div class="form-actions">
            <button type="submit" class="btn">Cập nhật User</button>
            <a href="${pageContext.request.contextPath}/admin/user/list" class="btn btn-secondary">Hủy</a>
        </div>
    </form>
</div>
