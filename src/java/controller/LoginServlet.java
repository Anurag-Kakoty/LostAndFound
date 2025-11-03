package controller;

import dao.UserDAO;
import model.User;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO(); 

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Get parameters
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // 2. Call DAO to retrieve user by email
        User user = userDAO.getUserByEmail(email);

        // 3. Verify user and password
        if (user != null && user.getPassword().equals(password)) {
            // Login successful
            HttpSession session = request.getSession();
            
            // Store a non-sensitive version of the User object in the session
            // (e.g., removing password for security)
            user.setPassword(null); 
            session.setAttribute("currentUser", user); 
            
            // Redirect to the home page or item view
            response.sendRedirect("ViewItemsServlet"); 
        } else {
            // Login failed
            request.setAttribute("error", "Invalid email or password.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}