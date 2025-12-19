package StreamApiDemo;

import java.util.Objects;

public class Student {

    private String studentName;
    private double studentMarks;

    public String getStudentName() {
        return studentName;
    }

    public double getStudentMarks() {
        return studentMarks;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setStudentMarks(double studentMarks) {
        this.studentMarks = studentMarks;
    }

    public Student(String studentName, double studentMarks) {
        this.studentName = studentName;
        this.studentMarks = studentMarks;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Double.compare(studentMarks, student.studentMarks) == 0 && Objects.equals(studentName, student.studentName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentName, studentMarks);
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentName='" + studentName + '\'' +
                ", studentMarks=" + studentMarks +
                '}';
    }
}
