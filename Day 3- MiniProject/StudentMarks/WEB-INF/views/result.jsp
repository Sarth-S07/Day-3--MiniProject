
<%@ page import="java.util.List" %>
<%@ page import="model.Student" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Results</title>
</head>
<body>

    <h2>Student Marks Management System</h2>

    <h3>Student Records</h3>

    <%
        List<Student> students =
            (List<Student>) request.getAttribute("students");
    %>

    <table border="1" cellpadding="10">

        <tr>
            <th>Name</th>
            <th>Roll Number</th>
            <th>Java</th>
            <th>DBMS</th>
            <th>Computer Networks</th>
            <th>Total</th>
            <th>Percentage</th>
            <th>Grade</th>
        </tr>

        <%
            for (Student s : students) {
        %>

        <tr>
            <td><%= s.getName() %></td>
            <td><%= s.getRoll() %></td>
            <td><%= s.getJavaMarks() %></td>
            <td><%= s.getDbmsMarks() %></td>
            <td><%= s.getCnMarks() %></td>
            <td><%= s.calculateTotal() %></td>
            <td><%= s.calculatePercentage() %>%</td>
            <td><%= s.calculateGrade() %></td>
        </tr>

        <%
            }
        %>

    </table>

    <br>

    <a href="../../index.jsp">Add Another Student</a>

</body>
</html>
