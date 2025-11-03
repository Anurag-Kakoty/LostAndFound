package controller;

import dao.UserDAO;
import model.User;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
    
    // In a real application, inject the DAO or initialize it properly
    private UserDAO userDAO = new UserDAO(); 

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Get parameters from the form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password"); // WARNING: Must be hashed in production!

        User newUser = new User(name, email, phone, password);

        // 2. Call the DAO to register the user
        boolean success = userDAO.registerUser(newUser);

        // 3. Handle the result and redirect
        if (success) {
            // Registration successful, send user to the login page
            request.setAttribute("message", "Registration successful! Please log in.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            // Registration failed (e.g., email already exists)
            request.setAttribute("error", "Registration failed. That email may already be in use.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}