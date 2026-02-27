package com.insurance.config;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {

    private static final String persistance_unit = "insurance";
    private static EntityManagerFactory emf;

    static {
        try {
            emf = Persistence.createEntityManagerFactory(persistance_unit);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExceptionInInitializerError("Failed to initialize EntityManagerFactory.");
        }
    }

  
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

  
    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}