import java.util.List;

public record Student(int id, String name, int marks) {

    public static List<Student> getStudents() {
        return List.of(
            new Student(101, "Arun", 85),
            new Student(102, "Priya", 92),
            new Student(103, "Kumar", 45),
            new Student(104, "Divya", 76),
            new Student(105, "Rahul", 35),
            new Student(106, "Sneha", 68),
            new Student(107, "Vijay", 50),
            new Student(108, "Meena", 88),
            new Student(109, "Karthik", 42),
            new Student(110, "Anitha", 95)
        );
    }
}