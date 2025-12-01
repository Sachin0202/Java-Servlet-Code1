import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class calculator extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get input values
        double num1 = Double.parseDouble(request.getParameter("num1"));
        double num2 = Double.parseDouble(request.getParameter("num2"));
        String operation = request.getParameter("operation");

        double result = 0;
        String op = "";

        // Perform calculation
        switch (operation) {
            case "add":
                result = num1 + num2;
                op = "Addition";
                break;
            case "sub":
                result = num1 - num2;
                op = "Subtraction";
                break;
            case "mul":
                result = num1 * num2;
                op = "Multiplication";
                break;
            case "div":
                if (num2 != 0) {
                    result = num1 / num2;
                    op = "Division";
                } else {
                    out.println("<h3 style='color:red;'>Error: Division by zero!</h3>");
                    return;
                }
                break;
            default:
                out.println("<h3 style='color:red;'>Invalid Operation!</h3>");
                return;
        }

        // Display result
        out.println("<h2>Result of " + op + ":</h2>");
        out.println("<p>" + num1 + " and " + num2 + " = <b>" + result + "</b></p>");
        out.close();
    }
}
