import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;

public class Assignment1 {

    public static void main(String[] args) {

        List<Student> students = Student.getStudents();

        Predicate<Student> isPassed =
                student -> student.marks() >= 50;

        Function<Student, String> display =
                student -> student.id() + " - "
                + student.name() + " - "
                + student.marks();

        Consumer<String> print =
                result -> System.out.println(result);

        System.out.println("PASSED STUDENTS");

        students.stream()
                .filter(isPassed)
                .map(display)
                .forEach(print);
    }
}