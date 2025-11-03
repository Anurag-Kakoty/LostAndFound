package controller;

import dao.ItemDAO;
import model.Item;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ViewItemsServlet extends HttpServlet {
    
    private ItemDAO itemDAO = new ItemDAO(); 

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Call the DAO to get all items
        List<Item> items = itemDAO.getAllItems();
        
        // 2. Set the list of items as a request attribute
        request.setAttribute("itemsList", items);
        
        // 3. Forward the request and the data to the View (JSP)
        request.getRequestDispatcher("view_items.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Simple implementation: delegate POST requests to GET (e.g., refreshing list)
        doGet(request, response);
    }
}