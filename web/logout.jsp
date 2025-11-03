<%-- 
    Document   : logout
    Created on : 28-Oct-2025, 9:22:08 pm
    Author     : anura
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // Get the current session
    HttpSession currentSession = request.getSession(false);
    
    // Check if the session exists and invalidate it
    if (currentSession != null) {
        currentSession.invalidate();
    }
    
    // Redirect the user to the homepage after logout
    response.sendRedirect("index.jsp?message=You have been successfully logged out.");
%>