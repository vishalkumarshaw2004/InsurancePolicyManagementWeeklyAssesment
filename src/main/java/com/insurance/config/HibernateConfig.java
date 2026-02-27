package com.insurance.config;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class HibernateConfig {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("insurance");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}