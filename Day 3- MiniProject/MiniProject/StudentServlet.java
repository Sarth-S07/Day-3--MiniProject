
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");

        String name = request.getParameter("name");
        String roll = request.getParameter("roll");
        String course = request.getParameter("course");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Registration Successful!</h2>");

        out.println("Name: " + name + "<br>");
        out.println("Roll Number: " + roll + "<br>");
        out.println("Course: " + course + "<br>");

        out.println("</body></html>");
    }
}
