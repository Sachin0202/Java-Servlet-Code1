import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.Date;

public class SessionDemoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(true);

        Date createTime = new Date(session.getCreationTime());
        Date lastAccessTime = new Date(session.getLastAccessedTime());

        String title;
        Integer visitCount = (Integer) session.getAttribute("visitCount");
        String userID = (String) session.getAttribute("userID");

        if (visitCount == null) {
            title = "Welcome, First Time Visitor!";
            visitCount = 1;
            userID = "User_" + session.getId();
            session.setAttribute("userID", userID);
        } else {
            title = "Welcome Back!";
            visitCount += 1;
        }
        session.setAttribute("visitCount", visitCount);

        out.println("<html><head><title>Session Demo</title></head><body>");
        out.println("<h2>" + title + "</h2>");
        out.println("<p><b>Session ID:</b> " + session.getId() + "</p>");
        out.println("<p><b>User ID:</b> " + userID + "</p>");
        out.println("<p><b>Number of Visits:</b> " + visitCount + "</p>");
        out.println("<p><b>Session Created:</b> " + createTime + "</p>");
        out.println("<p><b>Last Accessed:</b> " + lastAccessTime + "</p>");

        out.println("<form action='SessionDemoServlet' method='get'>");
        out.println("<input type='submit' value='Refresh Page'>");
        out.println("</form>");

        out.println("<form action='LogoutServlet' method='post'>");
        out.println("<input type='submit' value='Destroy Session'>");
        out.println("</form>");

        out.println("</body></html>");
    }
}
