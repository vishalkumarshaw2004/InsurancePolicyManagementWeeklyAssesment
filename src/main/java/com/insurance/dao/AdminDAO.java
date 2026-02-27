package com.insurance.dao;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;

import com.insurance.config.HibernateConfig;
import com.insurance.entity.Admin;

public class AdminDAO {

    public void saveAdmin(Admin admin) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(admin);
        em.getTransaction().commit();
        em.close();
    }

    public Admin validateAdmin(String username, String password) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Admin a WHERE a.username=:u AND a.password=:p",
                    Admin.class)
                    .setParameter("u", username)
                    .setParameter("p", password)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
}