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

@WebServlet(urlPatterns = { "/admin/user/edit" })
public class UserEditController extends HttpServlet {
    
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
        
        try {
            String idStr = req.getParameter("id");
            if (idStr == null || idStr.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/user/list");
                return;
            }
            
            Long id = Long.parseLong(idStr);
            User user = userService.findById(id);
            
            if (user == null) {
                resp.sendRedirect(req.getContextPath() + "/admin/user/list");
                return;
            }
            
            req.setAttribute("user", user);
            RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/edit-user.jsp");
            dispatcher.forward(req, resp);
            
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/user/list");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/user/list");
        }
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
            String idStr = req.getParameter("id");
            if (idStr == null || idStr.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/user/list");
                return;
            }
            
            Long id = Long.parseLong(idStr);
            User existingUser = userService.findById(id);
            
            if (existingUser == null) {
                resp.sendRedirect(req.getContextPath() + "/admin/user/list");
                return;
            }
            
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String email = req.getParameter("email");
            String fullName = req.getParameter("fullName");
            String phone = req.getParameter("phone");
            String roleIdStr = req.getParameter("roleId");
            
            // Validation
            if (username == null || username.trim().isEmpty()) {
                req.setAttribute("error", "Tên đăng nhập không được để trống");
                req.setAttribute("user", existingUser);
                RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/edit-user.jsp");
                dispatcher.forward(req, resp);
                return;
            }
            
            if (password == null || password.trim().isEmpty()) {
                req.setAttribute("error", "Mật khẩu không được để trống");
                req.setAttribute("user", existingUser);
                RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/edit-user.jsp");
                dispatcher.forward(req, resp);
                return;
            }
            
            if (email == null || email.trim().isEmpty()) {
                req.setAttribute("error", "Email không được để trống");
                req.setAttribute("user", existingUser);
                RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/edit-user.jsp");
                dispatcher.forward(req, resp);
                return;
            }
            
            // Parse roleId
            Integer roleId = existingUser.getRoleId(); // Keep existing role if not provided
            if (roleIdStr != null && !roleIdStr.trim().isEmpty()) {
                try {
                    roleId = Integer.parseInt(roleIdStr);
                } catch (NumberFormatException e) {
                    // Keep existing role
                }
            }
            
            // Cập nhật thông tin user
            existingUser.setUsername(username.trim());
            existingUser.setPassword(password.trim());
            existingUser.setEmail(email.trim());
            existingUser.setFullName(fullName != null ? fullName.trim() : null);
            existingUser.setPhone(phone != null ? phone.trim() : null);
            existingUser.setRoleId(roleId);
            
            // Cập nhật user
            boolean success = userService.update(existingUser);
            
            if (success) {
                resp.sendRedirect(req.getContextPath() + "/admin/user/list");
            } else {
                req.setAttribute("error", "Không thể cập nhật user. Có thể tên đăng nhập hoặc email đã tồn tại.");
                req.setAttribute("user", existingUser);
                RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/edit-user.jsp");
                dispatcher.forward(req, resp);
            }
            
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/user/list");
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/edit-user.jsp");
            dispatcher.forward(req, resp);
        }
    }
}
