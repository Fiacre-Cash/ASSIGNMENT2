package com.assignment.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Assignment 2: Redirect Servlet
 * Handles redirect requests to Google with search query
 */
public class RedirectServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Set content type
        response.setContentType("text/html;charset=UTF-8");

        // Display redirect page with form
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Assignment 2 - Send Redirect</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>Assignment 2: Send Redirect</h1>");
        out.println("<div class='form-group'>");
        out.println("<label for='searchQuery'>Enter search term:</label>");
        out.println("<input type='text' id='searchQuery' name='searchQuery' placeholder='Enter what you want to search...'>");
        out.println("</div>");
        out.println("<button onclick='redirectToGoogle()' class='btn'>Fetch (Search on Google)</button>");
        out.println("<script>");
        out.println("function redirectToGoogle() {");
        out.println("  const searchQuery = document.getElementById('searchQuery').value;");
        out.println("  if (searchQuery.trim() === '') {");
        out.println("    alert('Please enter a search term');");
        out.println("    return;");
        out.println("  }");
        out.println("  // Redirect to servlet with search query as parameter");
        out.println("  window.location.href = '/servlet-assignments/redirect?query=' + encodeURIComponent(searchQuery);");
        out.println("}");
        out.println("document.getElementById('searchQuery').addEventListener('keypress', function(event) {");
        out.println("  if (event.key === 'Enter') {");
        out.println("    redirectToGoogle();");
        out.println("  }");
        out.println("});");
        out.println("</script>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
        out.close();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    /**
     * This method handles the redirect to Google
     * It's called when the query parameter is present
     */
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Check if query parameter is present
        String query = request.getParameter("query");
        
        if (query != null && !query.isEmpty()) {
            // Use sendRedirect to redirect to Google with search query
            String googleUrl = "https://www.google.com/search?q=" + 
                             java.net.URLEncoder.encode(query, "UTF-8");
            response.sendRedirect(googleUrl);
        } else {
            // If no query, show the form page
            super.service(request, response);
        }
    }
}
