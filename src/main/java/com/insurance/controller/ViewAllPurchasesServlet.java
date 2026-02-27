package com.insurance.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.insurance.entity.Purchase;
import com.insurance.service.PurchaseService;
@WebServlet("/ViewAllPurchasesServlet")
public class ViewAllPurchasesServlet extends HttpServlet {

    private PurchaseService purchaseService = new PurchaseService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("adminLogin.jsp");
            return;
        }

        List<Purchase> purchases = purchaseService.getPurchases();
        request.setAttribute("purchases", purchases);
        request.getRequestDispatcher("adminPurchases.jsp").forward(request, response);
    }
  
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}