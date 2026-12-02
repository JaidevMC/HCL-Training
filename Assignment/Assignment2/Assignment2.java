import java.util.List;
import java.util.Optional;

public class Assignment2 {

    public static String getGrade(int marks) {
        return switch (marks / 10) {
            case 10, 9 -> "A+";
            case 8 -> "A";
            case 7 -> "B";
            case 6 -> "C";
            case 5 -> "D";
            default -> "F";
        };
    }

    public static void main(String[] args) {

        List<Student> students = Student.getStudents();

        long passedCount = students.stream()
                .filter(s -> s.marks() >= 50)
                .count();

        int highestMark = students.stream()
                .mapToInt(Student::marks)
                .max()
                .orElse(0);

        double averageMark = students.stream()
                .mapToInt(Student::marks)
                .average()
                .orElse(0.0);

        Optional<Student> foundStudent = students.stream()
                .filter(s -> s.id() == 105)
                .findFirst();

        Optional<Student> missingStudent = students.stream()
                .filter(s -> s.id() == 999)
                .findFirst();

        String report = """
                ===== STUDENT PERFORMANCE REPORT =====

                Total Students  : %d
                Passed Students : %d
                Highest Mark    : %d
                Average Mark    : %.2f

                ======================================
                """.formatted(
                    students.size(),
                    passedCount,
                    highestMark,
                    averageMark
                );

        System.out.println(report);
        
        System.out.println("STUDENT SEARCH");

        System.out.println(
            foundStudent
                .map(s -> "Student Found: " + s.name())
                .orElse("Student Not Found")
        );

        System.out.println(
            missingStudent
                .map(s -> "Student Found: " + s.name())
                .orElse("Student Not Found")
        );

        System.out.println("\nSTUDENT GRADE REPORT");

        students.forEach(s ->
            System.out.println(
                s.name() + " - " + s.marks()
                + " - Grade: " + getGrade(s.marks())
            )
        );
    }
}