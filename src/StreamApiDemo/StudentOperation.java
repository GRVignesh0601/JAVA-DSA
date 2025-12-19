package StreamApiDemo;

import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.Collectors;

public class StudentOperation {

    Student[] students = {
            new Student("John", 85),
            new Student("Michael", 78),
            new Student("David", 92),
            new Student("Joseph", 88),
            new Student("Paul", 81),
            new Student("Peter", 90),
            new Student("Daniel", 76),
            new Student("Matthew", 84),
            new Student("Thomas", 89),
            new Student("Andrew", 73)
    };

    public void printAllStudentNames(){

        Arrays.stream(students)
                .map(student -> student.getStudentName())
                .forEach(System.out::println);
    }

    public void printAllStudentMarks(){
        Arrays.stream(students)
                .map(student -> student.getStudentMarks())
                .forEach(System.out::println);
    }

    public int totalNumberOfStudents(){

        return students.length;
    }

    public double avgMarksOfStudents() {

        return Arrays.stream(students)
                .filter(Objects::nonNull)
                .mapToDouble(Student::getStudentMarks)
                .average()
                .orElse(0.0);
    }


    public double maxMarks(){

            return Arrays.stream(students)
                    .mapToDouble(Student::getStudentMarks)
                    .max()
                    .orElse(0.0);
    }

    public double minMarks(){

        return Arrays.stream(students)
                .mapToDouble(Student::getStudentMarks)
                .min()
                .orElse(0.0);
    }

    public int above60Marks(){

        return (int) Arrays.stream(students)
                .filter(student -> student.getStudentMarks()>60)
                .count();
    }

    public void printPassedStudents(){

        Arrays.stream(students)
                .filter(student -> student.getStudentMarks()>=40)
                .forEach(System.out::println);
    }

    public void printFailedStudents(){

        Arrays.stream(students)
                .filter(student -> student.getStudentMarks()<40)
                .forEach(System.out::println);
    }

    public void convertToMap(){
        Map<String, Double> studentMap =
                Arrays.stream(students)
                        .collect(Collectors.toMap(
                                Student::getStudentName,
                                Student::getStudentMarks
                        ));

        studentMap.forEach((name, marks) ->
                System.out.println(name + " : " + marks)
        );
    }

    public double aboveAverage(){

        return Arrays.stream(students)
                .filter(student -> student.getStudentMarks()>avgMarksOfStudents())
                .count();
    }

    public double belowAverage(){

        return Arrays.stream(students)
                .filter(student -> student.getStudentMarks()<avgMarksOfStudents())
                .count();
    }

    public String topScorer() {
        return Arrays.stream(students)
                .max(Comparator.comparingDouble(Student::getStudentMarks))
                .map(Student::getStudentName)
                .orElseThrow(() -> new RuntimeException("No students found"));
    }

    public String secondTopScorer() {
        return Arrays.stream(students)
                .sorted(Comparator.comparingDouble(Student::getStudentMarks).reversed())
                .skip(1)
                .map(Student::getStudentName)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Not enough students"));
    }

    public List<String> studentsBetween70And90(){

        return Arrays.stream(students)
                .filter(student -> student.getStudentMarks() > 70 && student.getStudentMarks() < 90)
                .map(Student::getStudentName)
                .collect(Collectors.toList());
    }

    public String allStudentsPass(){

        boolean allStudentsPass = Arrays.stream(students)
                .allMatch(student -> student.getStudentMarks()>=40);

        return allStudentsPass ? "Yes, All Students had passed" : "No, Some of the students have not passed";
    }

    public String anyCentumStudents(){

        boolean anyStudentsCentum = Arrays.stream(students)
                .anyMatch(student -> student.getStudentMarks()==100);

        return anyStudentsCentum ? "Yes, Some of the students got centum" : "No, none of the student got centum";
    }

    public String firstStudentGot80(){

        return Arrays.stream(students)
                .filter(student -> student.getStudentMarks()>80)
                .map(Student::getStudentName)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No students got above 80"));
    }

    public int studentsDistinction(){

        return (int) Arrays.stream(students)
                .filter(student -> student.getStudentMarks()>=75)
                .count();
    }

    public List<String> distinctionWithDescOrder(){

        return Arrays.stream(students)
                .filter(student -> student.getStudentMarks()>=75)
                .sorted(Comparator.comparingDouble(Student::getStudentMarks).reversed())
                .map(Student::getStudentName)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {

        StudentOperation studentOperation = new StudentOperation();

        studentOperation.printAllStudentNames();

        studentOperation.printAllStudentMarks();

        int total = studentOperation.totalNumberOfStudents();

        System.out.println("total :" + total);

        double avg = studentOperation.avgMarksOfStudents();

        System.out.println("Avg :" + avg);

        double maxMarks= studentOperation.maxMarks();

        System.out.println("Maximum marks of the students :" + maxMarks);

        double minMarks= studentOperation.minMarks();

        System.out.println("Maximum marks of the students :" + minMarks);

        int above60Marks = studentOperation.above60Marks();

        System.out.println("Students scored more than 60 marks :" + above60Marks);

        studentOperation.printPassedStudents();

        studentOperation.printFailedStudents();

        studentOperation.convertToMap();

        double marksAboveAvg = studentOperation.aboveAverage();

        System.out.println(marksAboveAvg);

        double marksBelowAvg = studentOperation.belowAverage();

        System.out.println(marksBelowAvg);

        String topScorer = studentOperation.topScorer();

        System.out.println("students top score :" + topScorer);

        String secondTopScorer = studentOperation.secondTopScorer();

        System.out.println("students second top score :" + secondTopScorer);

        List<String> studentsBetween70And90 = studentOperation.studentsBetween70And90();

        System.out.println(studentsBetween70And90);

        String allStudentsPass = studentOperation.allStudentsPass();

        System.out.println(allStudentsPass);

        String anyStudentCentum = studentOperation.anyCentumStudents();

        System.out.println(anyStudentCentum);

        String firstStudentOf80 = studentOperation.firstStudentGot80();

        System.out.println("First student who got above 80 is :" + firstStudentOf80);

        int studentsDistinction = studentOperation.studentsDistinction();

        System.out.println("No. of students got distinction is : " + studentsDistinction);

        List<String> distinctionWithDescOrder = studentOperation.distinctionWithDescOrder();

        System.out.println("Distinction with descending order : " + distinctionWithDescOrder);
    }
}
