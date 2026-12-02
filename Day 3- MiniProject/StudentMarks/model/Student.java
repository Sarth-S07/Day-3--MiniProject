package model;

public class Student {

    // Student details
    private String name;
    private String roll;

    // Subject marks
    private double javaMarks;
    private double dbmsMarks;
    private double cnMarks;

    // Constructor
    public Student(String name, String roll,
                   double javaMarks, double dbmsMarks,
                   double cnMarks) {

        this.name = name;
        this.roll = roll;
        this.javaMarks = javaMarks;
        this.dbmsMarks = dbmsMarks;
        this.cnMarks = cnMarks;
    }

    // Calculate total marks
    public double calculateTotal() {
        return javaMarks + dbmsMarks + cnMarks;
    }

    // Calculate percentage
    public double calculatePercentage() {
        return calculateTotal() / 3;
    }

    // Calculate grade
    public String calculateGrade() {

        double percentage = calculatePercentage();

        if (percentage >= 90)
            return "A+";
        else if (percentage >= 80)
            return "A";
        else if (percentage >= 70)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 40)
            return "D";
        else
            return "Fail";
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getRoll() {
        return roll;
    }

    public double getJavaMarks() {
    return javaMarks;
}

public double getDbmsMarks() {
    return dbmsMarks;
}

public double getCnMarks() {
    return cnMarks;
}
}