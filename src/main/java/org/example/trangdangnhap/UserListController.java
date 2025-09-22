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
import java.util.List;

@WebServlet(urlPatterns = { "/admin/user/list" })
public class UserListController extends HttpServlet {
    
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
            // Lấy danh sách tất cả user
            List<User> userList = userService.findAll();
            
            req.setAttribute("userList", userList);
            req.setAttribute("currentUser", currentUser);
            
            RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/list-user.jsp");
            dispatcher.forward(req, resp);
            
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Có lỗi xảy ra khi tải danh sách user: " + e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("/Views/admin/list-user.jsp");
            dispatcher.forward(req, resp);
        }
    }
}
