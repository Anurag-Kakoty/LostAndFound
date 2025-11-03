<%-- 
    Document   : register
    Created on : 28-Oct-2025, 9:16:11 pm
    Author     : anura
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Register - Lost & Found</title>
        <link rel="stylesheet" href="css/style.css"> <%-- Link to external CSS if you have one --%>
    </head>
    <body>
        <h1>Register for Lost & Found</h1>
        <hr>
        
        <%-- Display Error Message if present --%>
        <% 
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <p style="color: red; font-weight: bold;"><%= error %></p>
        <% 
            }
        %>

        <form action="RegisterServlet" method="POST">
            <label for="name">Name:</label>
            <input type="text" id="name" name="name" required><br><br>

            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required><br><br>

            <label for="phone">Phone:</label>
            <input type="text" id="phone" name="phone"><br><br>
            
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required><br><br>

            <input type="submit" value="Register">
        </form>
        
        <p>Already have an account? <a href="login.jsp">Login here</a>.</p>
    </body>
</html>
