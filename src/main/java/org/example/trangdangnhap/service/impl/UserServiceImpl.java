package org.example.trangdangnhap.service.impl;

import org.example.trangdangnhap.dao.UserDAO;
import org.example.trangdangnhap.dao.impl.UserDAOJPAImpl;
import org.example.trangdangnhap.model.User;
import org.example.trangdangnhap.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {
    
    private final UserDAO userDAO = new UserDAOJPAImpl();

    @Override
    public boolean insert(User user) {
        System.out.println("DEBUG SERVICE: Inserting user: " + user.getUsername());
        
        // Validation
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            System.out.println("DEBUG SERVICE: Username is null or empty");
            return false;
        }
        
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            System.out.println("DEBUG SERVICE: Email is null or empty");
            return false;
        }
        
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            System.out.println("DEBUG SERVICE: Password is null or empty");
            return false;
        }
        
        // Check if username already exists
        boolean usernameExists = isUsernameExists(user.getUsername());
        System.out.println("DEBUG SERVICE: Username exists check result: " + usernameExists);
        
        if (usernameExists) {
            System.out.println("DEBUG SERVICE: Username already exists, returning false");
            return false;
        }
        
        // Check if email already exists
        boolean emailExists = isEmailExists(user.getEmail());
        System.out.println("DEBUG SERVICE: Email exists check result: " + emailExists);
        
        if (emailExists) {
            System.out.println("DEBUG SERVICE: Email already exists, returning false");
            return false;
        }
        
        boolean daoResult = userDAO.insert(user);
        return daoResult;
    }

    @Override
    public boolean update(User user) {
        // Validation
        if (user.getId() == null || user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return false;
        }
        
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            return false;
        }
        
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            return false;
        }
        
        // Check if username already exists (excluding current user)
        if (isUsernameExistsForUpdate(user.getUsername(), user.getId())) {
            return false;
        }
        
        // Check if email already exists (excluding current user)
        if (isEmailExistsForUpdate(user.getEmail(), user.getId())) {
            return false;
        }
        
        return userDAO.update(user);
    }

    @Override
    public boolean delete(Long id) {
        if (id == null) {
            return false;
        }
        return userDAO.delete(id);
    }

    @Override
    public User findById(Long id) {
        if (id == null) {
            return null;
        }
        return userDAO.findById(id);
    }

    @Override
    public List<User> findAll() {
        return userDAO.findAll();
    }

    @Override
    public boolean isUsernameExists(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        return userDAO.isUsernameExists(username.trim());
    }

    @Override
    public boolean isEmailExists(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return userDAO.isEmailExists(email.trim());
    }

    @Override
    public boolean isUsernameExistsForUpdate(String username, Long excludeId) {
        if (username == null || username.trim().isEmpty() || excludeId == null) {
            return false;
        }
        return userDAO.isUsernameExistsForUpdate(username.trim(), excludeId);
    }

    @Override
    public boolean isEmailExistsForUpdate(String email, Long excludeId) {
        if (email == null || email.trim().isEmpty() || excludeId == null) {
            return false;
        }
        return userDAO.isEmailExistsForUpdate(email.trim(), excludeId);
    }

    @Override
    public boolean updateProfile(Long userId, String fullName, String phone, String avatar) {
        if (userId == null) {
            return false;
        }
        return userDAO.updateProfile(userId, fullName, phone, avatar);
    }

    // Legacy methods for existing controllers
    @Override
    public boolean register(User user) {
        return userDAO.registerUser(user);
    }

    @Override
    public User login(String username, String password) {
        return userDAO.loginUser(username, password);
    }

    @Override
    public boolean changePassword(Long userId, String currentPassword, String newPassword) {
        if (userId == null || currentPassword == null || newPassword == null) {
            return false;
        }
        
        // Verify current password
        User user = userDAO.findById(userId);
        if (user == null || !user.getPassword().equals(currentPassword)) {
            return false;
        }
        
        return userDAO.updatePassword(userId, newPassword);
    }

    @Override
    public boolean forgotPassword(String email, String newPassword) {
        if (email == null || newPassword == null) {
            return false;
        }
        return userDAO.updatePasswordByEmail(email, newPassword);
    }
}