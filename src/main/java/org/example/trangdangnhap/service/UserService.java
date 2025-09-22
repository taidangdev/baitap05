package org.example.trangdangnhap.service;

import org.example.trangdangnhap.model.User;
import java.util.List;

public interface UserService {
    boolean insert(User user);
    
    boolean update(User user);
    
    boolean delete(Long id);
    
    User findById(Long id);
    
    List<User> findAll();
    
    boolean isUsernameExists(String username);
    
    boolean isEmailExists(String email);
    
    boolean isUsernameExistsForUpdate(String username, Long excludeId);
    
    boolean isEmailExistsForUpdate(String email, Long excludeId);
    
    boolean updateProfile(Long userId, String fullName, String phone, String avatar);
    
    // Legacy methods for existing controllers
    boolean register(User user);
    
    User login(String username, String password);
    
    boolean changePassword(Long userId, String currentPassword, String newPassword);
    
    boolean forgotPassword(String email, String newPassword);
}