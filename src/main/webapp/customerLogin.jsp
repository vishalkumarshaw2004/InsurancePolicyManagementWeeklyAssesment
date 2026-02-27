<html>
<head>
<title>Customer Login</title>
</head>
<body>

<h2>Customer Login</h2>

<form action="customerLogin" method="post">
    Email: <input type="email" name="email" required/><br><br>
    Password: <input type="password" name="password" required/><br><br>
    <input type="submit" value="Login"/>
</form>

<%
    if(request.getParameter("error") != null){
%>
    <p style="color:red;">Invalid Credentials!</p>
<%
    }
%>

<br>
<a href="customerRegister.jsp">New User? Register</a>

</body>
</html>