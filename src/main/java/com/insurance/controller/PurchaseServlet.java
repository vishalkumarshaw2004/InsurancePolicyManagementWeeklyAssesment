package com.insurance.controller;

import java.io.IOException;
import java.time.LocalDate;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import com.insurance.entity.Customer;
import com.insurance.entity.Policy;
import com.insurance.entity.Purchase;
import com.insurance.service.CustomerService;
import com.insurance.service.PolicyService;
import com.insurance.service.PurchaseService;

public class PurchaseServlet extends HttpServlet {

    private PurchaseService purchaseService = new PurchaseService();
    private CustomerService customerService = new CustomerService();
    private PolicyService policyService = new PolicyService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("customerDashboard.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Customer customer = (Customer) (session != null ? session.getAttribute("customer") : null);

        if(customer == null) {
            response.sendRedirect("customerLogin.jsp");
            return;
        }

        try {
            Long policyId = Long.parseLong(request.getParameter("policyId"));
            Policy policy = policyService.getPolicy(policyId);

            if(policy == null) {
                response.sendRedirect("customerDashboard.jsp?success=false");
                return;
            }

            Purchase purchase = new Purchase();
            purchase.setCustomer(customer);
            purchase.setPolicy(policy);
            purchase.setPurchaseDate(LocalDate.now());

            purchaseService.purchasePolicy(purchase);

            response.sendRedirect("customerDashboard.jsp?success=true");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("customerDashboard.jsp?success=false");
        }
    }
}