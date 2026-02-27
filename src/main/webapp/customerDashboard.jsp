<%@ page import="java.util.*, com.insurance.entity.Policy, com.insurance.service.PolicyService" %>
<%
    // Check if customer is logged in
    if(session.getAttribute("customer") == null){
        response.sendRedirect("customerLogin.jsp");
        return;
    }

    PolicyService service = new PolicyService(); // Use pure Hibernate inside service
    List<Policy> policies = service.getAllPolicies();
%>

<html>
<head>
    <title>Customer Dashboard</title>
</head>
<body>

<h2>Available Policies</h2>

<table border="1">
<tr>
    <th>Name</th>
    <th>Premium</th>
    <th>Duration</th>
    <th>Action</th>
</tr>

<%
    for(Policy p : policies){
%>
<tr>
    <td><%= p.getName() %></td>
    <td><%= p.getPremium() %></td>
    <td><%= p.getDuration() %></td>
    <td>
        <form action="purchasePolicy" method="post">
            <input type="hidden" name="policyId" value="<%= p.getId() %>" />
            <input type="submit" value="Buy" />
        </form>
    </td>
</tr>
<%
    }
%>
</table>

<br>
<a href="viewMyPolicies">View My Policies</a>

</body>
</html>