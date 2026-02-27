package com.insurance.service;

import java.util.List;

import com.insurance.dao.CustomerDAO;
import com.insurance.entity.Customer;

public class CustomerService {

    private CustomerDAO customerDAO = new CustomerDAO();

    public void registerCustomer(Customer customer) {
        customerDAO.saveCustomer(customer);
    }

    public Customer login(String email, String password) {
        return customerDAO.validateCustomer(email, password);
    }

    public Customer getCustomer(Long id) {
        return customerDAO.getCustomerById(id);
    }

    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }
    public Customer getCustomerByEmail(String email) {
        return customerDAO.getCustomerByEmail(email);
    }
}