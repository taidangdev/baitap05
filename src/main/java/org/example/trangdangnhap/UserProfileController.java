package org.example.trangdangnhap;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import org.example.trangdangnhap.model.User;
import org.example.trangdangnhap.service.UserService;
import org.example.trangdangnhap.service.impl.UserServiceImpl;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@WebServlet(name = "userProfileController", urlPatterns = {"/profile"})
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2, // 2MB
    maxFileSize = 1024 * 1024 * 10,      // 10MB
    maxRequestSize = 1024 * 1024 * 50    // 50MB
)
public class UserProfileController extends HttpServlet {
    private final UserService userService = new UserServiceImpl();
    
    // Upload directory
    private static final String UPLOAD_DIR = "images/avatars";
    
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
        
        // Lấy thông tin user mới nhất từ database
        User user = userService.findById(currentUser.getId());
        if (user != null) {
            req.setAttribute("user", user);
        } else {
            req.setAttribute("user", currentUser);
        }
        
        req.getRequestDispatcher("/Views/profile.jsp").forward(req, resp);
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
        
        User currentUser = (User) session.getAttribute("currentUser");
        
        try {
            // Lấy thông tin từ form
            String fullName = req.getParameter("fullName");
            String phone = req.getParameter("phone");
            
            // Xử lý upload file
            String avatarFileName = null;
            Part filePart = req.getPart("avatar");
            
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = getFileName(filePart);
                if (fileName != null && !fileName.isEmpty()) {
                    // Validate file type
                    if (isValidImageFile(fileName)) {
                        // Generate unique filename
                        String fileExtension = getFileExtension(fileName);
                        String uniqueFileName = UUID.randomUUID().toString() + fileExtension;
                        
                        // Get upload path
                        String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
                        
                        // Create directory if not exists
                        File uploadDir = new File(uploadPath);
                        if (!uploadDir.exists()) {
                            uploadDir.mkdirs();
                        }
                        
                        // Save file
                        Path filePath = Paths.get(uploadPath, uniqueFileName);
                        try (InputStream fileContent = filePart.getInputStream()) {
                            Files.copy(fileContent, filePath, StandardCopyOption.REPLACE_EXISTING);
                            avatarFileName = uniqueFileName;
                        }
                    } else {
                        req.setAttribute("error", "Chỉ được upload file ảnh (JPG, PNG, GIF)");
                        doGet(req, resp);
                        return;
                    }
                }
            }
            
            // Cập nhật profile
            boolean success = userService.updateProfile(currentUser.getId(), fullName, phone, avatarFileName);
            
            if (success) {
                // Cập nhật session với thông tin mới
                User updatedUser = userService.findById(currentUser.getId());
                if (updatedUser != null) {
                    session.setAttribute("currentUser", updatedUser);
                }
                
                req.setAttribute("message", "Cập nhật profile thành công!");
            } else {
                req.setAttribute("error", "Cập nhật profile thất bại. Vui lòng thử lại.");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
        }
        
        doGet(req, resp);
    }
    
    private String getFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        if (contentDisposition != null) {
            String[] tokens = contentDisposition.split(";");
            for (String token : tokens) {
                if (token.trim().startsWith("filename")) {
                    return token.substring(token.indexOf("=") + 2, token.length() - 1);
                }
            }
        }
        return null;
    }
    
    private boolean isValidImageFile(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return false;
        }
        
        String extension = getFileExtension(fileName).toLowerCase();
        return extension.equals(".jpg") || extension.equals(".jpeg") || 
               extension.equals(".png") || extension.equals(".gif");
    }
    
    private String getFileExtension(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return "";
        }
        
        int lastDotIndex = fileName.lastIndexOf(".");
        if (lastDotIndex > 0 && lastDotIndex < fileName.length() - 1) {
            return fileName.substring(lastDotIndex);
        }
        return "";
    }
}
