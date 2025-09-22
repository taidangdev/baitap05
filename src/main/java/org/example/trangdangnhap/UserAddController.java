package org.example.trangdangnhap;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.trangdangnhap.model.User;
import org.example.trangdangnhap.service.UserService;
import org.example.trangdangnhap.service.impl.UserServiceImpl;

import java.io.IOException;

@WebServlet(urlPatterns = { "/admin/user/add" })
public class UserAddController extends HttpServlet {
    
    UserService userService = new UserServiceImpl();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        // Kiểm tra đăng nhập
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/add-user.jsp");
        dispatcher.forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        // Kiểm tra đăng nhập
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        try {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String email = req.getParameter("email");
            String fullName = req.getParameter("fullName");
            String phone = req.getParameter("phone");
            String roleIdStr = req.getParameter("roleId");
            
            // Validation
            if (username == null || username.trim().isEmpty()) {
                req.setAttribute("error", "Tên đăng nhập không được để trống");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/add-user.jsp");
                dispatcher.forward(req, resp);
                return;
            }
            
            if (password == null || password.trim().isEmpty()) {
                req.setAttribute("error", "Mật khẩu không được để trống");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/add-user.jsp");
                dispatcher.forward(req, resp);
                return;
            }
            
            if (email == null || email.trim().isEmpty()) {
                req.setAttribute("error", "Email không được để trống");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/add-user.jsp");
                dispatcher.forward(req, resp);
                return;
            }
            
            // Parse roleId
            Integer roleId = 3; // Default to user role
            if (roleIdStr != null && !roleIdStr.trim().isEmpty()) {
                try {
                    roleId = Integer.parseInt(roleIdStr);
                } catch (NumberFormatException e) {
                    roleId = 3; // Default to user role
                }
            }
            
            // Tạo user mới
            User newUser = new User();
            newUser.setUsername(username.trim());
            newUser.setPassword(password.trim());
            newUser.setEmail(email.trim());
            newUser.setFullName(fullName != null ? fullName.trim() : null);
            newUser.setPhone(phone != null ? phone.trim() : null);
            newUser.setRoleId(roleId);
            
            // Thêm user
            boolean success = userService.insert(newUser);
            
            if (success) {
                resp.sendRedirect(req.getContextPath() + "/admin/user/list");
            } else {
                req.setAttribute("error", "Không thể thêm user. Có thể tên đăng nhập hoặc email đã tồn tại.");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/add-user.jsp");
                dispatcher.forward(req, resp);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/add-user.jsp");
            dispatcher.forward(req, resp);
        }
    }
}
