package com.insurance.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.insurance.entity.Policy;
import com.insurance.service.PolicyService;

public class AddPolicyServlet extends HttpServlet {

    private PolicyService policyService = new PolicyService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect to admin dashboard if accessed via GET
        response.sendRedirect("adminDashboard.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("adminLogin.jsp");
            return;
        }

        String name = request.getParameter("name");
        double premium = Double.parseDouble(request.getParameter("premium"));
        int duration = Integer.parseInt(request.getParameter("duration"));

        Policy policy = new Policy();
        policy.setName(name);
        policy.setPremium(premium);
        policy.setDuration(duration);

        policyService.addPolicy(policy);

        response.sendRedirect("adminDashboard.jsp?success=true");
    }
}