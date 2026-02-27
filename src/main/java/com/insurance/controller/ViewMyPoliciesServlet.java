package com.insurance.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import com.insurance.entity.Customer;
import com.insurance.entity.Purchase;
import com.insurance.service.PurchaseService;

public class ViewMyPoliciesServlet extends HttpServlet {

    private PurchaseService purchaseService = new PurchaseService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Customer customer = (Customer) (session != null ? session.getAttribute("customer") : null);

        if(customer == null) {
            response.sendRedirect("customerLogin.jsp");
            return;
        }

        // Fetch purchases
        List<Purchase> purchases = purchaseService.getPurchasesByCustomer(customer.getId());

        // <-- ADD THIS DEBUG CODE HERE
        System.out.println("Customer ID: " + customer.getId());
        System.out.println("Number of purchases: " + purchases.size());

        request.setAttribute("purchases", purchases);
        request.getRequestDispatcher("myPolicies.jsp").forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}