<%@ page import="java.util.*,com.insurance.entity.Policy,com.insurance.service.PolicyService" %>
<%
    if(session.getAttribute("admin")==null){
        response.sendRedirect("adminLogin.jsp");
        return;
    }

    PolicyService service = new PolicyService();
    List<Policy> policies = service.getAllPolicies();
%>

<html>
<head>
<title>Admin Dashboard</title>
</head>
<body>

<h2>Welcome Admin</h2>

<h3>Add New Policy</h3>
<form action="addPolicy" method="post">
    Name: <input type="text" name="name" required/><br><br>
    Premium: <input type="number" step="0.01" name="premium" required/><br><br>
    Duration (months): <input type="number" name="duration" required/><br><br>
    <input type="submit" value="Add Policy"/>
</form>

<hr>

<h3>Available Policies</h3>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Premium</th>
    <th>Duration</th>
</tr>

<%
    for(Policy p : policies){
%>
<tr>
    <td><%=p.getId()%></td>
    <td><%=p.getName()%></td>
    <td><%=p.getPremium()%></td>
    <td><%=p.getDuration()%></td>
</tr>
<%
    }
%>
</table>

<br>
<a href="ViewAllPurchasesServlet">View All Purchases</a>

</body>
</html>