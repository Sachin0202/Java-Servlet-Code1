import java.io.*;  
import jakarta.servlet.*;  
import jakarta.servlet.http.*;  

public class WelcomeServlet extends HttpServlet {  

    public void doPost(HttpServletRequest request, HttpServletResponse response)  
            throws ServletException, IOException {  
          
        response.setContentType("text/html");  
        PrintWriter out = response.getWriter();  

        // Get the username and display a welcome message
        String username = request.getParameter("userName");  
        out.print("Welcome " + username);  
    }  
}