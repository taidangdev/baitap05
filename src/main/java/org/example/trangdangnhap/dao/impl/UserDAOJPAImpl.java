package org.example.trangdangnhap.dao.impl;

import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import org.example.trangdangnhap.dao.UserDAO;
import org.example.trangdangnhap.model.User;
import org.example.trangdangnhap.util.JPAUtil;

import java.util.List;

/**
 * JPA implementation of UserDAO
 */
public class UserDAOJPAImpl implements UserDAO {
    
    @Override
    public boolean registerUser(User user) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                // Check if username already exists
                if (isUsernameExists(user.getUsername())) {
                    return false;
                }
                
                // Check if email already exists
                if (isEmailExists(user.getEmail())) {
                    return false;
                }
                
                entityManager.persist(user);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public User loginUser(String username, String password) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<User> query = entityManager.createQuery(
                    "SELECT u FROM User u WHERE u.username = :username AND u.password = :password", 
                    User.class
                );
                query.setParameter("username", username);
                query.setParameter("password", password);
                
                return query.getSingleResult();
            } catch (NoResultException e) {
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        });
    }
    
    @Override
    public boolean isUsernameExists(String username) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<Long> query = entityManager.createQuery(
                    "SELECT COUNT(u) FROM User u WHERE u.username = :username", 
                    Long.class
                );
                query.setParameter("username", username);
                
                return query.getSingleResult() > 0;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public boolean updatePassword(Long userId, String newPassword) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                User user = entityManager.find(User.class, userId);
                if (user != null) {
                    user.setPassword(newPassword);
                    entityManager.merge(user);
                    return true;
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public boolean isEmailExists(String email) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<Long> query = entityManager.createQuery(
                    "SELECT COUNT(u) FROM User u WHERE u.email = :email", 
                    Long.class
                );
                query.setParameter("email", email);
                
                return query.getSingleResult() > 0;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public boolean updatePasswordByEmail(String email, String newPassword) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<User> query = entityManager.createQuery(
                    "SELECT u FROM User u WHERE u.email = :email", 
                    User.class
                );
                query.setParameter("email", email);
                
                User user = query.getSingleResult();
                if (user != null) {
                    user.setPassword(newPassword);
                    entityManager.merge(user);
                    return true;
                }
                return false;
            } catch (NoResultException e) {
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public User getUserByEmail(String email) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<User> query = entityManager.createQuery(
                    "SELECT u FROM User u WHERE u.email = :email", 
                    User.class
                );
                query.setParameter("email", email);
                
                return query.getSingleResult();
            } catch (NoResultException e) {
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        });
    }
    
    @Override
    public User findById(Long id) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                return entityManager.find(User.class, id);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        });
    }
    
    @Override
    public boolean insert(User user) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                entityManager.persist(user);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public boolean update(User user) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                entityManager.merge(user);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public boolean delete(Long id) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                User user = entityManager.find(User.class, id);
                if (user != null) {
                    entityManager.remove(user);
                    return true;
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public List<User> findAll() {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<User> query = entityManager.createQuery(
                    "SELECT u FROM User u ORDER BY u.createdAt DESC", 
                    User.class
                );
                return query.getResultList();
            } catch (Exception e) {
                e.printStackTrace();
                return List.of();
            }
        });
    }
    
    @Override
    public boolean isUsernameExistsForUpdate(String username, Long excludeId) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<Long> query = entityManager.createQuery(
                    "SELECT COUNT(u) FROM User u WHERE u.username = :username AND u.id != :excludeId", 
                    Long.class
                );
                query.setParameter("username", username);
                query.setParameter("excludeId", excludeId);
                
                return query.getSingleResult() > 0;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public boolean isEmailExistsForUpdate(String email, Long excludeId) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<Long> query = entityManager.createQuery(
                    "SELECT COUNT(u) FROM User u WHERE u.email = :email AND u.id != :excludeId", 
                    Long.class
                );
                query.setParameter("email", email);
                query.setParameter("excludeId", excludeId);
                
                return query.getSingleResult() > 0;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public boolean updateProfile(Long userId, String fullName, String phone, String avatar) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                User user = entityManager.find(User.class, userId);
                if (user != null) {
                    if (fullName != null && !fullName.trim().isEmpty()) {
                        user.setFullName(fullName.trim());
                    }
                    if (phone != null && !phone.trim().isEmpty()) {
                        user.setPhone(phone.trim());
                    }
                    if (avatar != null && !avatar.trim().isEmpty()) {
                        user.setAvatar(avatar.trim());
                    }
                    entityManager.merge(user);
                    return true;
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
}
