package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;

public class AcademicResult implements Serializable {
    private String cadetId;
    private String term;
    private String courseCode;
    private double marks;
    private String grade;
    private boolean isPublished;

    public AcademicResult(String cadetId, String term, String courseCode, double marks,
                          String grade, boolean isPublished) {
        this.cadetId = cadetId;
        this.term = term;
        this.courseCode = courseCode;
        this.marks = marks;
        this.grade = grade;
        this.isPublished = isPublished;
    }

    public double calculateGPA() {
        if (marks >= 80) {
            return 4.00;
        } else if (marks >= 75) {
            return 3.75;
        } else if (marks >= 70) {
            return 3.50;
        } else if (marks >= 65) {
            return 3.25;
        } else if (marks >= 60) {
            return 3.00;
        } else if (marks >= 55) {
            return 2.75;
        } else if (marks >= 50) {
            return 2.50;
        } else if (marks >= 45) {
            return 2.25;
        } else if (marks >= 40) {
            return 2.00;
        }
        return 0.00;
    }

    public String getCadetId() {
        return cadetId;
    }

    public String getTerm() {
        return term;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }

    public boolean isPublished() {
        return isPublished;
    }
}