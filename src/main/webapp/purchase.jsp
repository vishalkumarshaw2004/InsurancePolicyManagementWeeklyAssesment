<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List"%>
<%@ page import="com.insurance.entity.Policy"%>
<%@ page import="com.insurance.service.PolicyService"%>
<!DOCTYPE html>
<html>
<head>
    <title>Purchase Insurance Policy</title>
</head>
<body>
    <h2>Purchase Insurance Policy</h2>

    <% if (request.getParameter("success") != null) { %>
        <p>Policy purchased successfully!</p>
    <% } %>

    <%
        PolicyService policyService = new PolicyService();
        List<Policy> policies = policyService.getAllPolicies();
    %>

    <form action="purchasePolicy" method="post">
        <div>
            <label for="customerId">Customer ID</label>
            <input type="number" id="customerId" name="customerId" required>
        </div>

        <div>
            <label for="policyId">Select Policy</label>
            <select id="policyId" name="policyId" required>
                <option value="">-- Select Policy --</option>
                <% for (Policy p : policies) { %>
                    <option value="<%= p.getId() %>"><%= p.getName() %> - $<%= p.getPremium() %></option>
                <% } %>
            </select>
        </div>

        <div>
            <button type="submit">Purchase</button>
        </div>
    </form>
</body>
</html>