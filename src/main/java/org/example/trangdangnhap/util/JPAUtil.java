package org.example.trangdangnhap.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.EntityTransaction;

/**
 * Utility class for managing JPA EntityManager and transactions
 */
public final class JPAUtil {
    
    private static final String PERSISTENCE_UNIT_NAME = "trangdangnhapPU";
    private static EntityManagerFactory entityManagerFactory;
    
    static {
        try {
            entityManagerFactory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create EntityManagerFactory", e);
        }
    }
    
    /**
     * Get EntityManager instance
     * @return EntityManager
     */
    public static EntityManager getEntityManager() {
        return entityManagerFactory.createEntityManager();
    }
    
    /**
     * Close EntityManagerFactory (should be called when application shuts down)
     */
    public static void closeEntityManagerFactory() {
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
        }
    }
    
    /**
     * Execute a transaction with automatic rollback on exception
     * @param operation The operation to execute within transaction
     * @param <T> Return type
     * @return Result of the operation
     */
    public static <T> T executeInTransaction(TransactionOperation<T> operation) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        
        try {
            transaction.begin();
            T result = operation.execute(entityManager);
            transaction.commit();
            return result;
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Transaction failed", e);
        } finally {
            entityManager.close();
        }
    }
    
    /**
     * Execute a transaction without return value
     * @param operation The operation to execute within transaction
     */
    public static void executeInTransaction(TransactionOperationVoid operation) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        
        try {
            transaction.begin();
            operation.execute(entityManager);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Transaction failed", e);
        } finally {
            entityManager.close();
        }
    }
    
    /**
     * Functional interface for operations that return a value
     */
    @FunctionalInterface
    public interface TransactionOperation<T> {
        T execute(EntityManager entityManager);
    }
    
    /**
     * Functional interface for operations that don't return a value
     */
    @FunctionalInterface
    public interface TransactionOperationVoid {
        void execute(EntityManager entityManager);
    }
    
    private JPAUtil() {
        // Utility class - prevent instantiation
    }
}
