import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

@jakarta.servlet.annotation.MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 1, // 1 MB
    maxFileSize = 1024 * 1024 * 10,      // 10 MB
    maxRequestSize = 1024 * 1024 * 15    // 15 MB
)
public class FileUploadServlet extends HttpServlet {

    private static final String UPLOAD_DIR = "uploads";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get the absolute path of the web application
        String applicationPath = request.getServletContext().getRealPath("");
        String uploadPath = applicationPath + File.separator + UPLOAD_DIR;

        // Create directory if it does not exist
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        try {
            // Get the uploaded file part
            Part filePart = request.getPart("file");
            String fileName = filePart.getSubmittedFileName();

            // Save file to server
            String filePath = uploadPath + File.separator + fileName;
            filePart.write(filePath);

            out.println("<h2>File uploaded successfully!</h2>");
            out.println("<p>Saved as: " + filePath + "</p>");
        } catch (Exception e) {
            out.println("<h2>File upload failed: " + e.getMessage() + "</h2>");
            e.printStackTrace();
        }
    }
}
