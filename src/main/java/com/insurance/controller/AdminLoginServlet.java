package com.insurance.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class AdminLoginServlet extends HttpServlet {

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("adminLogin.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	System.out.println("yessssssssssssssssssssssssssssssssssssssssss");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if(ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
        	System.out.println("Pass: "+username+":::::::::::: "+password);

            HttpSession session = request.getSession();
            session.setAttribute("admin", username);
            response.sendRedirect("adminDashboard.jsp");
        } else {
        	System.out.println("Failed: "+username+":::::::::::: "+password);
            response.sendRedirect("adminLogin.jsp?error=true");
        }
    }
}