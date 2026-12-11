import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamValidation {

    public static void main(String[] args) {

        List<Book> books = List.of(
            new Book(1, "Core Java", "Programming", 500),
            new Book(2, "Python", "Programming", 400),
            new Book(3, "MySQL", "Database", 350),
            new Book(4, "Oracle", "Database", 600),
            new Book(5, "Networking", "Networking", 300)
        );

        // Task 1: Filter books with price >= 500

        List<String> expensiveBooks = books.stream()
                .filter(b -> b.price() >= 500)
                .map(Book::title)
                .toList();

        System.out.println("Task 1: Books with price >= 500");
        System.out.println(expensiveBooks);

        List<String> expectedBooks =
                List.of("Core Java", "Oracle");

        System.out.println("Validation: " +
                expensiveBooks.equals(expectedBooks));


        // Task 2: Count books by category

        Map<String, Long> categoryCount = books.stream()
                .collect(Collectors.groupingBy(
                        Book::category,
                        Collectors.counting()
                ));

        System.out.println("\nTask 2: Category-wise count");
        System.out.println(categoryCount);

        Map<String, Long> expectedCount = Map.of(
                "Programming", 2L,
                "Database", 2L,
                "Networking", 1L
        );

        System.out.println("Validation: " +
                categoryCount.equals(expectedCount));


        // Task 3: Calculate average price

        double averagePrice = books.stream()
                .mapToDouble(Book::price)
                .average()
                .orElse(0.0);

        System.out.println("\nTask 3: Average price");
        System.out.println(averagePrice);

        System.out.println("Validation: " +
                (Math.abs(averagePrice - 430.0) < 0.0001));
    }
}