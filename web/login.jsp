<%-- 
    Document   : login
    Created on : 28-Oct-2025, 9:20:05 pm
    Author     : anura
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login - Lost & Found</title>
    </head>
    <body>
        <h1>User Login</h1>
        <hr>
        
        <%-- Display Message (e.g., successful registration) or Error --%>
        <% 
            String message = (String) request.getAttribute("message");
            String error = (String) request.getAttribute("error");
            
            if (message != null) {
        %>
            <p style="color: green; font-weight: bold;"><%= message %></p>
        <% 
            } else if (error != null) {
        %>
            <p style="color: red; font-weight: bold;"><%= error %></p>
        <% 
            }
        %>

        <form action="LoginServlet" method="POST">
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required><br><br>
            
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required><br><br>

            <input type="submit" value="Login">
        </form>
        
        <p>Don't have an account? <a href="register.jsp">Register here</a>.</p>
    </body>
</html>