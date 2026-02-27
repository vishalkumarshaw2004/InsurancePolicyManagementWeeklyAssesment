<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Insurance Policy</title>
</head>
<body>
    <h2>Add New Insurance Policy</h2>

    <% if (request.getParameter("success") != null) { %>
        <p>Policy added successfully!</p>
    <% } %>

    <form action="addPolicy" method="post">
        <div>
            <label for="name">Policy Name</label>
            <input type="text" id="name" name="name" required>
        </div>

        <div>
            <label for="premium">Premium Amount</label>
            <input type="number" step="0.01" id="premium" name="premium" required>
        </div>

        <div>
            <label for="duration">Duration (months)</label>
            <input type="number" id="duration" name="duration" required>
        </div>

        <div>
            <button type="submit">Add Policy</button>
        </div>
    </form>
</body>
</html>