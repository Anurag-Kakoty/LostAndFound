<%-- 
    Document   : upload_item
    Created on : 28-Oct-2025, 9:20:42 pm
    Author     : anura
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.User"%>
<%
    // Security check: If user is not logged in, redirect them
    User currentUser = (User) session.getAttribute("currentUser");
    if (currentUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Upload Item</title>
    </head>
    <body>
        <h1>Upload a Lost or Found Item</h1>
        <p>Welcome, <%= currentUser.getName() %>! (<a href="logout.jsp">Logout</a>)</p>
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

        <%-- IMPORTANT: enctype="multipart/form-data" is required for file uploads --%>
        <form action="UploadItemServlet" method="POST" enctype="multipart/form-data">
            
            <label for="title">Title (e.g., Red Wallet or Found Keys):</label>
            <input type="text" id="title" name="title" required><br><br>

            <label for="description">Description:</label>
            <textarea id="description" name="description" rows="4" cols="50" required></textarea><br><br>

            <label for="location">Last seen/Found at Location:</label>
            <input type="text" id="location" name="location" required><br><br>

            <label for="status">Status:</label>
            <select id="status" name="status" required>
                <option value="lost">Lost</option>
                <option value="found">Found</option>
            </select><br><br>

            <label for="image">Image:</label>
            <input type="file" id="image" name="image" accept="image/*"><br><br>

            <input type="submit" value="Submit Item">
        </form>
        
        <p><a href="ViewItemsServlet">View All Items</a></p>
    </body>
</html>