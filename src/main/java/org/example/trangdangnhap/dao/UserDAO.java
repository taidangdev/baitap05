package org.example.trangdangnhap.dao;

import org.example.trangdangnhap.model.User;
import java.util.List;

public interface UserDAO {
    boolean registerUser(User user);

    User loginUser(String username, String password);

    boolean isUsernameExists(String username);
    
    boolean updatePassword(Long userId, String newPassword);
    
    boolean isEmailExists(String email);
    
    boolean updatePasswordByEmail(String email, String newPassword);
    
    User getUserByEmail(String email);
    
    User findById(Long id);
    
    boolean updateProfile(Long userId, String fullName, String phone, String avatar);
    
    // CRUD operations for user management
    boolean insert(User user);
    
    boolean update(User user);
    
    boolean delete(Long id);
    
    List<User> findAll();
    
    boolean isUsernameExistsForUpdate(String username, Long excludeId);
    
    boolean isEmailExistsForUpdate(String email, Long excludeId);
}


