package com.insurance.dao;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import java.util.List;

import com.insurance.config.HibernateConfig;
import com.insurance.entity.Customer;

public class CustomerDAO {

    public void saveCustomer(Customer customer) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(customer);
        em.getTransaction().commit();
        em.close();
    }

    public Customer validateCustomer(String email, String password) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Customer c WHERE c.email=:e AND c.password=:p",
                    Customer.class)
                    .setParameter("e", email)
                    .setParameter("p", password)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public Customer getCustomerById(Long id) {
        EntityManager em = HibernateConfig.getEntityManager();
        Customer customer = em.find(Customer.class, id);
        em.close();
        return customer;
    }

    public List<Customer> getAllCustomers() {
        EntityManager em = HibernateConfig.getEntityManager();
        List<Customer> list =
                em.createQuery("FROM Customer", Customer.class)
                        .getResultList();
        em.close();
        return list;
    }
    public Customer getCustomerByEmail(String email) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Customer c WHERE c.email=:e", Customer.class)
                    .setParameter("e", email)
                    .getSingleResult();
        } catch (NoResultException ex) {
            return null;
        } finally {
            em.close();
        }
    }
}