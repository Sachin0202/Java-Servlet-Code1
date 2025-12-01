import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;

public class Session extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(true);

        Date createTime = new Date(session.getCreationTime());
        Date lastAccessTime = new Date(session.getLastAccessedTime());

        String title = "Welcome Back to my website";
        Integer visitCount = 0;
        String visitCountKey = "visitCount";
        String userIDKey = "userID";
        String userID = "ABCD";

        if (session.isNew()) {
            title = "Welcome to my website";
            session.setAttribute(userIDKey, userID);
        } else {
            // Prevent NullPointerException if visitCount is not set
            Integer oldCount = (Integer) session.getAttribute(visitCountKey);
            if (oldCount != null) {
                visitCount = oldCount;
            }
            visitCount++;
            userID = (String) session.getAttribute(userIDKey);
        }
        session.setAttribute(visitCountKey, visitCount);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String docType = "<!DOCTYPE html>\n";

        out.println(docType +
            "<html>\n" +
            "<head><title>" + title + "</title></head>\n" +
            "<body bgcolor=\"#f0f0f0\">\n" +
            "<h1 align=\"center\">" + title + "</h1>\n" +
            "<h2 align=\"center\">Session Information</h2>\n" +
            "<table border=\"1\" align=\"center\">\n" +
            "<tr bgcolor=\"#949494\">\n" +
            "<th>Session info</th><th>Value</th>\n" +
            "</tr>\n" +
            "<tr>\n" +
            "<td>Session ID</td>\n" +
            "<td>" + session.getId() + "</td>\n" +
            "</tr>\n" +
            "<tr>\n" +
            "<td>Creation Time</td>\n" +
            "<td>" + createTime + "</td>\n" +
            "</tr>\n" +
            "<tr>\n" +
            "<td>Last Access Time</td>\n" +
            "<td>" + lastAccessTime + "</td>\n" +
            "</tr>\n" +
            "<tr>\n" +
            "<td>User ID</td>\n" +
            "<td>" + userID + "</td>\n" +
            "</tr>\n" +
            "<tr>\n" +
            "<td>Number of Visits</td>\n" +
            "<td>" + visitCount + "</td>\n" +
            "</tr>\n" +
            "</table>\n" +
            "</body>\n" +
            "</html>"
        );
    }
}
