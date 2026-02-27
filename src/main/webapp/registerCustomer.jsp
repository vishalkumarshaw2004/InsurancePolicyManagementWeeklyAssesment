<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Customer Registration</title>
</head>
<body>
    <h2>Register as Customer</h2>

    <% if (request.getParameter("success") != null) { %>
        <p>Registration successful!</p>
     <p>Your Customer ID is: <strong><%= request.getAttribute("customerId") %></strong></p>
    <% } %>

   <html>
<head>
<title>Customer Register</title>
</head>
<body>

<h2>Customer Registration</h2>

<form action="registerCustomer" method="post">
    Name: <input type="text" name="name" required/><br><br>
    Email: <input type="email" name="email" required/><br><br>
    Phone: <input type="text" name="phone" required/><br><br>
    ID Proof: <input type="text" name="idProof" required/><br><br>
    Password: <input type="password" name="password" required/><br><br>
    <input type="submit" value="Register"/>
</form>

<br>
<a href="customerLogin.jsp">Already have account? Login</a>

</body>
</html>
        
        
    </form>
</body>
</html>