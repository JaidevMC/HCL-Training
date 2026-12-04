import java.util.List;
import java.util.Set;
import java.util.Map;

public class ModernJavaLab {
    sealed interface Shape permits Circle, Rectangle, Triangle {
    }
    record Circle(double radius) implements Shape {

        Circle {
            if (radius <= 0) {
                throw new IllegalArgumentException("Radius must be positive");
            }
        }
    }

    record Rectangle(double length, double width) implements Shape {

        Rectangle {
            if (length <= 0 || width <= 0) {
                throw new IllegalArgumentException("Length and width must be positive");
            }
        }
    }

    record Triangle(double base, double height) implements Shape {

        Triangle {
            if (base <= 0 || height <= 0) {
                throw new IllegalArgumentException("Base and height must be positive");
            }
        }
    }

    static double calculateArea(Shape shape) {

        return switch (shape) {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.length() * r.width();
            case Triangle t -> 0.5 * t.base() * t.height();
        };
    }

    static void displayInvoice() {

        String invoice = """
                --------------------------------
                       INVOICE DETAILS
                --------------------------------
                Customer Name : John
                Invoice Number: INV101
                Product       : Java Course
                Amount        : Rs. 5000
                Status        : PAID
                --------------------------------
                Thank you for your purchase!
                """;

        System.out.println(invoice);
    }

    static void stringMethods() {

        System.out.println("\nSTRING METHODS");

        String userInput = "   Java Programming   ";

        System.out.println("Original: [" + userInput + "]");

        System.out.println("After strip: [" + userInput.strip() + "]");

        String emptyInput = "   ";

        System.out.println("Is blank: " + emptyInput.isBlank());

        String message = """
                Welcome to Library
                Book issued successfully
                Return before due date
                """;

        System.out.println("\nLines:");

        message.lines().forEach(System.out::println);

        System.out.println("\nRepeat:");

        System.out.println("Java ".repeat(3));
    }

    static void immutableCollections() {

        System.out.println("\nIMMUTABLE COLLECTIONS");

        List<String> books = List.of(
                "Java Programming",
                "Database Management",
                "Computer Networks"
        );

        Set<String> categories = Set.of(
                "Programming",
                "Database",
                "Networking"
        );

        Map<Integer, String> bookMap = Map.of(
                101, "Java Programming",
                102, "Database Management",
                103, "Computer Networks"
        );

        System.out.println("Books: " + books);

        System.out.println("Categories: " + categories);

        System.out.println("Book Map: " + bookMap);

        try {
            books.add("Python Programming");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify immutable list");
        }

        try {
            categories.add("Science");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify immutable set");
        }

        try {
            bookMap.put(104, "Operating Systems");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify immutable map");
        }
    }

    static void varExample() {
        System.out.println("\nVAR KEYWORD");
        var studentName = "Arun";
        var studentAge = 21;
        var studentMarks = List.of(85, 90, 95);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student Age: " + studentAge);
        System.out.println("Student Marks: " + studentMarks);
    }

    static String getBookStatus(String status) {

        return switch (status) {
            case "AVAILABLE" -> "Book is available";
            case "ISSUED" -> "Book is currently issued";
            case "RESERVED" -> "Book is reserved";
            default -> "Unknown book status";
        };
    }

    public static void main(String[] args) {
        System.out.println("MODERN JAVA FEATURES LAB");
        System.out.println("\nSHAPE AREA CALCULATION");
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(10, 5);
        Shape triangle = new Triangle(8, 6);
        System.out.println("Circle Area: " + calculateArea(circle));
        System.out.println("Rectangle Area: " + calculateArea(rectangle));
        System.out.println("Triangle Area: " + calculateArea(triangle));
        System.out.println("\nPATTERN MATCHING");

        if (circle instanceof Circle c) {
            System.out.println("Circle radius: " + c.radius());
        }

        if (rectangle instanceof Rectangle r) {
            System.out.println("Rectangle length: " + r.length());
        }
        displayInvoice();
        stringMethods();
        immutableCollections();
        varExample();
        System.out.println("\nBOOK STATUS");

        System.out.println(getBookStatus("AVAILABLE"));

        System.out.println(getBookStatus("ISSUED"));

        System.out.println(getBookStatus("RESERVED"));

        System.out.println(getBookStatus("UNKNOWN"));

        System.out.println("\nPROGRAM COMPLETED");
    }
}
