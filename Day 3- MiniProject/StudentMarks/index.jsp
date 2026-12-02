
<!DOCTYPE html>
<html>
<head>
    <title>Student Marks Management</title>
</head>
<body>

    <h2>Student Marks Management System</h2>

    <h3>Enter Student Details</h3>

    <form action="StudentServlet" method="post">

        Name:
        <input type="text" name="name" required>
        <br><br>

        Roll Number:
        <input type="text" name="roll" required>
        <br><br>

        Java Marks:
        <input type="number" name="javaMarks"
               min="0" max="100" required>
        <br><br>

        DBMS Marks:
        <input type="number" name="dbmsMarks"
               min="0" max="100" required>
        <br><br>

        Computer Networks Marks:
        <input type="number" name="cnMarks"
               min="0" max="100" required>
        <br><br>

        <input type="submit" value="Submit">

    </form>

</body>
</html>
