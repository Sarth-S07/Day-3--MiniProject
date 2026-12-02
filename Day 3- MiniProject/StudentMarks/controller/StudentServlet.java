
package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Student;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    // Stores all student records
    private static List<Student> students = new ArrayList<>();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Receive data from the JSP form
        String name = request.getParameter("name");
        String roll = request.getParameter("roll");

        double javaMarks = Double.parseDouble(
            request.getParameter("javaMarks"));

        double dbmsMarks = Double.parseDouble(
            request.getParameter("dbmsMarks"));

        double cnMarks = Double.parseDouble(
            request.getParameter("cnMarks"));

        // Create a Student object
        Student student = new Student(
            name, roll, javaMarks, dbmsMarks, cnMarks);

        // Add student to the list
        students.add(student);

        // Send the list to the result page
        request.setAttribute("students", students);

        // Forward request to the View
        request.getRequestDispatcher(
            "/WEB-INF/views/result.jsp").forward(request, response);
    }
}
