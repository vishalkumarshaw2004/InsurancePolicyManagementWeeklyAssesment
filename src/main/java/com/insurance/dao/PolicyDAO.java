package com.insurance.dao;

import java.util.List;
import javax.persistence.EntityManager;

import com.insurance.config.HibernateConfig;
import com.insurance.entity.Policy;

public class PolicyDAO {

    public void savePolicy(Policy policy) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(policy);
        em.getTransaction().commit();
        em.close();
    }

    public List<Policy> getAllPolicies() {
        EntityManager em = HibernateConfig.getEntityManager();
        List<Policy> list =
                em.createQuery("FROM Policy", Policy.class)
                        .getResultList();
        em.close();
        return list;
    }

    public Policy getPolicyById(Long id) {
        EntityManager em = HibernateConfig.getEntityManager();
        Policy policy = em.find(Policy.class, id);
        em.close();
        return policy;
    }
}