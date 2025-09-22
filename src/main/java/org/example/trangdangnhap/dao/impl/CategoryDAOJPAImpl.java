package org.example.trangdangnhap.dao.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.example.trangdangnhap.dao.CategoryDAO;
import org.example.trangdangnhap.model.Category;
import org.example.trangdangnhap.util.JPAUtil;

import java.util.List;

/**
 * JPA implementation of CategoryDAO
 */
public class CategoryDAOJPAImpl implements CategoryDAO {
    
    @Override
    public boolean insert(Category category) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                entityManager.persist(category);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    @Override
    public boolean update(Category category) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                entityManager.merge(category);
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
                Category category = entityManager.find(Category.class, id);
                if (category != null) {
                    entityManager.remove(category);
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
    public Category findById(Long id) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                return entityManager.find(Category.class, id);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        });
    }
    
    @Override
    public List<Category> findByUserId(Long userId) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<Category> query = entityManager.createQuery(
                    "SELECT c FROM Category c WHERE c.userId = :userId ORDER BY c.createdAt DESC", 
                    Category.class
                );
                query.setParameter("userId", userId);
                return query.getResultList();
            } catch (Exception e) {
                e.printStackTrace();
                return List.of();
            }
        });
    }
    
    @Override
    public List<Category> findAll() {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<Category> query = entityManager.createQuery(
                    "SELECT c FROM Category c ORDER BY c.createdAt DESC", 
                    Category.class
                );
                return query.getResultList();
            } catch (Exception e) {
                e.printStackTrace();
                return List.of();
            }
        });
    }
    
    @Override
    public boolean isNameExists(String name, Long userId) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<Long> query = entityManager.createQuery(
                    "SELECT COUNT(c) FROM Category c WHERE c.name = :name AND c.userId = :userId", 
                    Long.class
                );
                query.setParameter("name", name);
                query.setParameter("userId", userId);
                
                return query.getSingleResult() > 0;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        });
    }
    
    /**
     * Find categories by name (case insensitive)
     */
    public List<Category> findByNameContaining(String name) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<Category> query = entityManager.createQuery(
                    "SELECT c FROM Category c WHERE LOWER(c.name) LIKE LOWER(:name) ORDER BY c.createdAt DESC", 
                    Category.class
                );
                query.setParameter("name", "%" + name + "%");
                return query.getResultList();
            } catch (Exception e) {
                e.printStackTrace();
                return List.of();
            }
        });
    }
    
    /**
     * Count categories by user
     */
    public long countByUserId(Long userId) {
        return JPAUtil.executeInTransaction(entityManager -> {
            try {
                TypedQuery<Long> query = entityManager.createQuery(
                    "SELECT COUNT(c) FROM Category c WHERE c.userId = :userId", 
                    Long.class
                );
                query.setParameter("userId", userId);
                return query.getSingleResult();
            } catch (Exception e) {
                e.printStackTrace();
                return 0L;
            }
        });
    }
}
