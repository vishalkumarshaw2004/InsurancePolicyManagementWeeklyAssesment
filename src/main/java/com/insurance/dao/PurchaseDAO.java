package com.insurance.dao;

import java.util.List;
import javax.persistence.EntityManager;

import com.insurance.config.HibernateConfig;
import com.insurance.entity.Purchase;

public class PurchaseDAO {

    public void savePurchase(Purchase purchase) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(purchase);
        em.getTransaction().commit();
        em.close();
    }

    public List<Purchase> getAllPurchases() {
        EntityManager em = HibernateConfig.getEntityManager();
        List<Purchase> list = em.createQuery("from Purchase", Purchase.class).getResultList();
        em.close();
        return list;
    }

    // Get purchases by customer
    public List<Purchase> getPurchasesByCustomer(Long customerId) {
        EntityManager em = HibernateConfig.getEntityManager();
        List<Purchase> list = em.createQuery(
            "SELECT p FROM Purchase p JOIN FETCH p.policy WHERE p.customer.id = :id", Purchase.class)
            .setParameter("id", customerId)
            .getResultList();
        em.close();
        return list;
    }
}