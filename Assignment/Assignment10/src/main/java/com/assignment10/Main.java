
package com.assignment10;

import com.assignment10.srp.MemberService;
import com.assignment10.strategy.FacultyFineStrategy;
import com.assignment10.strategy.FineCalculator;
import com.assignment10.strategy.StudentFineStrategy;
import com.assignment10.dependencyinjection.EmailNotification;
import com.assignment10.dependencyinjection.NotificationManager;

import com.assignment10.patterns.factory.NotificationFactory;
import com.assignment10.patterns.adapter.LegacySmsGateway;
import com.assignment10.patterns.adapter.SmsNotificationAdapter;
import com.assignment10.patterns.repository.Book;
import com.assignment10.patterns.repository.BookRepository;
import com.assignment10.patterns.repository.InMemoryBookRepository;
import com.assignment10.patterns.builder.LibraryBook;

public class Main {

    public static void main(String[] args) {

        // Requirement 1: SRP
        System.out.println("=== SRP Demonstration ===");

        MemberService memberService = new MemberService();

        memberService.registerMember("John", "john@example.com");

        // Requirement 2: Strategy Pattern
        System.out.println("\n=== Strategy Pattern Demonstration ===");

        FineCalculator calculator =
                new FineCalculator(new StudentFineStrategy());

        System.out.println("Student fine for 4 days: Rs. "
                + calculator.calculate(4));

        calculator.setStrategy(new FacultyFineStrategy());

        System.out.println("Faculty fine for 4 days: Rs. "
                + calculator.calculate(4));

        // Requirement 3: Constructor Injection
        System.out.println("\n=== Constructor Injection Demonstration ===");

        NotificationManager manager =
                new NotificationManager(new EmailNotification());

        manager.notifyUser("Your library book is due tomorrow.");

        // Requirement 4A: Factory Pattern
        System.out.println("\n=== Factory Pattern Demonstration ===");

        NotificationManager emailManager =
                new NotificationManager(
                        NotificationFactory.createNotification("email"));

        emailManager.notifyUser("Your book is available.");

        NotificationManager smsManager =
                new NotificationManager(
                        NotificationFactory.createNotification("sms"));

        smsManager.notifyUser("Your book is overdue.");

        // Requirement 4B: Adapter Pattern
        System.out.println("\n=== Adapter Pattern Demonstration ===");

        SmsNotificationAdapter adapter =
                new SmsNotificationAdapter(new LegacySmsGateway());

        NotificationManager adapterManager =
                new NotificationManager(adapter);

        adapterManager.notifyUser("Your reservation is confirmed.");

        // Requirement 4C: Repository Pattern
        System.out.println("\n=== Repository Pattern Demonstration ===");

        BookRepository repository = new InMemoryBookRepository();

        repository.save(new Book(1, "Clean Code"));
        repository.save(new Book(2, "Think Like a Monk"));

        System.out.println("Available books:");

        for (Book book : repository.findAll()) {
            System.out.println(book.getId() + " - " + book.getTitle());
        }

        // Requirement 4D: Builder Pattern
        System.out.println("\n=== Builder Pattern Demonstration ===");

        LibraryBook libraryBook = new LibraryBook.Builder(
                "Effective Java",
                "Joshua Bloch")
                .isbn("9780134685991")
                .category("Programming")
                .build();

        libraryBook.displayDetails();
    }
}