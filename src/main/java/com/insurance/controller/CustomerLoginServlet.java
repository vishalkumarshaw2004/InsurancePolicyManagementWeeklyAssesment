package com.insurance.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import com.insurance.entity.Customer;
import com.insurance.service.CustomerService;

public class CustomerLoginServlet extends HttpServlet {

    private CustomerService customerService = new CustomerService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("customerLogin.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password"); // optional if you store password

        // Fetch customer by email (you can implement a getCustomerByEmail)
        Customer customer = customerService.getCustomerByEmail(email);

        if(customer != null /* && password matches */) {
            HttpSession session = request.getSession();
            session.setAttribute("customer", customer);
            response.sendRedirect("customerDashboard.jsp");
        } else {
            response.sendRedirect("customerLogin.jsp?error=true");
        }
    }
}