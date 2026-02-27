<%@ page import="java.util.*,com.insurance.entity.Purchase" %>

<%
    if(session.getAttribute("customer")==null){
        response.sendRedirect("customerLogin.jsp");
        return;
    }

    List<Purchase> purchases =
            (List<Purchase>) request.getAttribute("purchases");
%>

<html>
<head>
<title>My Policies</title>
</head>
<body>

<h2>My Purchased Policies</h2>

<table border="1">
<tr>
    <th>Policy</th>
    <th>Premium</th>
    <th>Purchase Date</th>
</tr>

<%
    for(Purchase p : purchases){
%>
<tr>
    <td><%=p.getPolicy().getName()%></td>
    <td><%=p.getPolicy().getPremium()%></td>
    <td><%=p.getPurchaseDate()%></td>
</tr>
<%
    }
%>

</table>

<br>
<a href="customerDashboard.jsp">Back</a>

</body>
</html>