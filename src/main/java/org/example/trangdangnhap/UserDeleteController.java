package org.example.trangdangnhap;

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

@WebServlet(urlPatterns = { "/admin/user/delete" })
public class UserDeleteController extends HttpServlet {
    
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
        
        User currentUser = (User) session.getAttribute("currentUser");
        
        try {
            String idStr = req.getParameter("id");
            if (idStr == null || idStr.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/user/list");
                return;
            }
            
            Long id = Long.parseLong(idStr);
            
            // Kiểm tra user có tồn tại không
            User existingUser = userService.findById(id);
            if (existingUser == null) {
                resp.sendRedirect(req.getContextPath() + "/admin/user/list");
                return;
            }
            
            // Không cho phép xóa chính mình
            if (existingUser.getId().equals(currentUser.getId())) {
                resp.sendRedirect(req.getContextPath() + "/admin/user/list");
                return;
            }
            
            // Xóa user
            userService.delete(id);
            
            resp.sendRedirect(req.getContextPath() + "/admin/user/list");
            
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/user/list");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/user/list");
        }
    }
}
