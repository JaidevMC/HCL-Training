import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // 1. Create 10 student records
        // Immutable collection

        List<Student> students = List.of(
            new Student(1, "Arun", "ECE", 5, 85, 90, 80),
            new Student(2, "Ravi", "CSE", 5, 70, 65, 75),
            new Student(3, "Priya", "ECE", 5, 95, 92, 98),
            new Student(4, "Kumar", "IT", 5, 60, 70, 65),
            new Student(5, "Divya", "CSE", 5, 88, 85, 90),
            new Student(6, "Karthik", "MECH", 5, 55, 60, 65),
            new Student(7, "Sneha", "ECE", 5, 78, 82, 80),
            new Student(8, "Vijay", "IT", 5, 72, 75, 78),
            new Student(9, "Anitha", "CSE", 5, 91, 89, 93),
            new Student(10, "Rahul", "MECH", 5, 65, 68, 70)
        );

        // 2. Display all students

        System.out.println("\n--- ALL STUDENTS ---");

        students.forEach(System.out::println);


        // 3. Filter students scoring more than 75%
        // Predicate and lambda expression

        System.out.println("\n--- STUDENTS ABOVE 75% ---");

        Predicate<Student> highScorer =
                student -> student.getPercentage() > 75;

        students.stream()
                .filter(highScorer)
                .forEach(System.out::println);


        // 4. Calculate overall average marks

        double average = students.stream()
                .mapToDouble(Student::getAverageMarks)
                .average()
                .orElse(0.0);

        System.out.printf(
                "\nOverall Average Marks: %.2f%n", average);


        // 5. Identify the highest scoring student

        System.out.println("\n--- TOPPER ---");

        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(
                        Student::getTotalMarks));

        topper.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("No students available")
        );


        // 6. Group students by department

        System.out.println("\n--- DEPARTMENT-WISE STUDENTS ---");

        Map<String, List<Student>> groupedStudents =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment));

        groupedStudents.forEach((department, studentList) -> {

            System.out.println("\nDepartment: " + department);

            studentList.forEach(System.out::println);
        });


        // 7. Sort students by total marks
        // Descending order

        System.out.println("\n--- RANK LIST ---");

        students.stream()
                .sorted(Comparator.comparingDouble(
                        Student::getTotalMarks).reversed())
                .forEach(System.out::println);


        // 8. Search student using Optional

        System.out.println("\n--- STUDENT SEARCH ---");

        int searchId = 3;

        Optional<Student> result = findStudent(students, searchId);

        result.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Student not found")
        );


        // Demonstrate unavailable student

        findStudent(students, 100).ifPresentOrElse(
                System.out::println,
                () -> System.out.println(
                        "Student with ID 100 not found")
        );


        // 9. Generate department-wise performance report

        System.out.println("\n--- DEPARTMENT PERFORMANCE ---");

        System.out.println(generateReport(students));


        // 10. Asynchronous report generation

        System.out.println("\n--- ASYNCHRONOUS REPORT ---");

        CompletableFuture<String> future =
                CompletableFuture.supplyAsync(
                        () -> generateReport(students));

        System.out.println("Report generation started...");

        future.thenAccept(System.out::println).join();

        System.out.println("Report generation completed.");
    }


    // Search method using Optional

    public static Optional<Student> findStudent(
            List<Student> students, int id) {

        return students.stream()
                .filter(student -> student.getStudentId() == id)
                .findFirst();
    }


    // Department-wise performance report

    public static String generateReport(List<Student> students) {

        Map<String, Double> departmentAverage =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment,
                                Collectors.averagingDouble(
                                        Student::getPercentage)));

        Map<String, Long> departmentCount =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment,
                                Collectors.counting()));

        StringBuilder report = new StringBuilder();

        report.append("Department Performance Report\n");
        report.append("---------------------------------------\n");

        departmentAverage.forEach((department, average) -> {

            report.append(String.format(
                    "Department: %-4s | Students: %d | Average: %.2f%%%n",
                    department,
                    departmentCount.get(department),
                    average
            ));
        });

        return report.toString();
    }
}