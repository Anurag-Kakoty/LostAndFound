<%-- 
    Document   : view_items
    Created on : 28-Oct-2025, 9:21:11 pm
    Author     : anura
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Item"%>
<%@page import="model.User"%>
<%@page import="java.util.List"%>
<%@page import="java.text.SimpleDateFormat"%>
<%
    // Check for user login status (optional, but good practice for personalized views)
    User currentUser = (User) session.getAttribute("currentUser");
    
    // Retrieve the list of items from the servlet
    List<Item> itemsList = (List<Item>) request.getAttribute("itemsList");
    
    // Check for success message from redirects (e.g., after upload)
    String message = request.getParameter("message");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lost & Found Items</title>
        <style>
            table, th, td { border: 1px solid black; border-collapse: collapse; padding: 8px; }
            th { background-color: #f2f2f2; }
            .lost { color: red; font-weight: bold; }
            .found { color: green; font-weight: bold; }
            /* Added class for null/unknown status as a safeguard */
            .unknown { color: gray; font-style: italic; } 
        </style>
    </head>
    <body>
        <h1>All Lost and Found Items</h1>
        <p>
            <% if (currentUser != null) { %>
                Welcome, **<%= currentUser.getName() %>**! | 
                <a href="upload_item.jsp">Upload New Item</a> | 
                <a href="logout.jsp">Logout</a>
            <% } else { %>
                <a href="login.jsp">Login</a> or <a href="register.jsp">Register</a> to post an item.
            <% } %>
        </p>
        <hr>
        
        <% if (message != null) { %>
            <p style="color: blue; font-weight: bold;"><%= message %></p>
        <% } %>

        <% if (itemsList == null || itemsList.isEmpty()) { %>
            <p>No items have been posted yet.</p>
        <% } else { %>
            <table>
                <thead>
                    <tr>
                        <th>Status</th>
                        <th>Title</th>
                        <th>Location</th>
                        <th>Description</th>
                        <th>Image</th>
                        <th>Date Posted</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy HH:mm");
                        for (Item item : itemsList) {
                            
                            //SAFEGUARD AGAINST NULL STATUS
                            String itemStatus = item.getStatus();
                            // Assign safe defaults if status is null 
                            String displayStatus = (itemStatus != null) ? itemStatus.toUpperCase() : "N/A";
                            String statusClass = (itemStatus != null) ? itemStatus : "unknown";

                            // SAFEGUARD AGAINST NULL UPLOAD DATE
                            String displayDate = (item.getUploadDate() != null) ? sdf.format(item.getUploadDate()) : "N/A";
                    %>
                    <tr>
                        <td class="<%= statusClass %>"><%= displayStatus %></td>
                        <td><%= item.getTitle() %></td>
                        <td><%= item.getLocation() %></td>
                        <td><%= item.getDescription() %></td>
                        <td>
                            <% if (item.getImagePath() != null && !item.getImagePath().isEmpty()) { %>
                                <img src="<%= item.getImagePath() %>" alt="<%= item.getTitle() %>" style="width: 100px; height: auto;">
                            <% } else { %>
                                No Image
                            <% } %>
                        </td>
                        <td><%= displayDate %></td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        <% } %>
    </body>
</html>