package controller;

import dao.ItemDAO;
import model.Item;
import model.User;
import java.io.IOException;
import java.io.InputStream;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import java.nio.charset.StandardCharsets;

// The configuration that enables file upload parsing
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
                 maxFileSize = 1024 * 1024 * 10,       // 10MB
                 maxRequestSize = 1024 * 1024 * 50     // 50MB
                 
)
public class UploadItemServlet extends HttpServlet {
    
    private ItemDAO itemDAO = new ItemDAO();    
    private static final String UPLOAD_DIR = "uploads";    

    // --- Helper to safely extract non-file parameters from a multipart request ---
    private String getStringParameter(HttpServletRequest request, String name) throws IOException, ServletException {
        // 1. Try the standard way first (may work if Tomcat resolved multipart)
        String value = request.getParameter(name);
        if (value != null && !value.trim().isEmpty()) {
            return value;
        }

        // 2. If that fails (the reason for your null data), try reading as a Part
        for (Part part : request.getParts()) {
            if (part.getName().equals(name)) {
                // Check if it's a regular text field (no file name)
                if (part.getSubmittedFileName() == null) { 
                    try (InputStream is = part.getInputStream()) {
                        // Read the content of the text part
                        value = new String(is.readAllBytes(), StandardCharsets.UTF_8).trim();
                        return value.isEmpty() ? null : value;
                    }
                }
            }
        }
        return null; // Return null if not found
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        User currentUser = (session != null) ? (User) session.getAttribute("currentUser") : null;

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        // Use the robust getStringParameter method for all text inputs
        String title = getStringParameter(request, "title");
        String description = getStringParameter(request, "description");
        String location = getStringParameter(request, "location");
        String status = getStringParameter(request, "status");    

        // Ensure mandatory text fields are not null/empty before proceeding
        if (title == null || description == null || location == null) {
             request.setAttribute("error", "Error: One or more required fields were missing. Cannot read form data.");
             request.getRequestDispatcher("upload_item.jsp").forward(request, response);
             return;
        }

        // Ensure status is valid for the DB CHECK constraint
        if (status == null || (!status.equalsIgnoreCase("lost") && !status.equalsIgnoreCase("found"))) {
             status = "lost"; 
             System.err.println("WARNING: Status parameter was missing or invalid. Defaulting to 'lost'.");
        }
        
        String imagePath = "";    
        
        try {
            Part filePart = request.getPart("image");    
            if (filePart != null && filePart.getSize() > 0) {
                
                String fileName = filePart.getSubmittedFileName();
                String uniqueFileName = System.currentTimeMillis() + "_" + fileName.replaceAll("\\s+", "_");
                
                String applicationPath = request.getServletContext().getRealPath("");
                String uploadFilePath = applicationPath + java.io.File.separator + UPLOAD_DIR + java.io.File.separator + uniqueFileName;
                
                // Ensure the upload directory exists
                java.io.File fileSaveDir = new java.io.File(applicationPath + java.io.File.separator + UPLOAD_DIR);
                if (!fileSaveDir.exists()) {
                    fileSaveDir.mkdirs();
                }
                
                filePart.write(uploadFilePath);    
                
                imagePath = UPLOAD_DIR + "/" + uniqueFileName;
            }
        } catch (Exception e) {
            System.err.println("File upload failed: " + e.getMessage());
        }

        Item newItem = new Item();
        newItem.setTitle(title);
        newItem.setDescription(description);
        newItem.setLocation(location);
        newItem.setStatus(status);
        newItem.setImagePath(imagePath);
        newItem.setUserId(currentUser.getUserId()); 

        boolean success = itemDAO.uploadItem(newItem);

        if (success) {
            response.sendRedirect("ViewItemsServlet?message=Item uploaded successfully!");
        } else {
            request.setAttribute("error", "Failed to upload item. Please try again. Check server logs for DB error.");
            request.getRequestDispatcher("upload_item.jsp").forward(request, response);
        }
    }
}