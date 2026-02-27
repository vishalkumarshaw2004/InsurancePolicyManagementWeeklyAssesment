<%@ page import="java.util.*, com.insurance.entity.Purchase" %>
<%
    // Check if admin is logged in
    if(session.getAttribute("admin") == null){
        response.sendRedirect("adminLogin.jsp");
        return;
    }

    // The servlet must set "purchases" attribute
    List<Purchase> purchases = (List<Purchase>) request.getAttribute("purchases");
%>

<html>
<head>
    <title>All Purchases</title>
</head>
<body>

<h2>All Purchased Policies</h2>

<table border="1">
<tr>
    <th>Customer</th>
    <th>Policy</th>
    <th>Purchase Date</th>
</tr>

<%
    if (purchases != null) {
        for(Purchase p : purchases){
%>
<tr>
    <td><%= p.getCustomer().getName() %></td>
    <td><%= p.getPolicy().getName() %></td>
    <td><%= p.getPurchaseDate() %></td>
</tr>
<%
        }
    } else {
%>
<tr>
    <td colspan="3">No purchases found</td>
</tr>
<%
    }
%>
</table>

<br>
<a href="adminDashboard.jsp">Back</a>

</body>
</html>