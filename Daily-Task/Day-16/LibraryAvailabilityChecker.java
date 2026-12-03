
import java.util.concurrent.CompletableFuture;

public class LibraryAvailabilityChecker {

    static class BookService {

        public String checkAvailability(String bookName, int delay, boolean shouldFail) {

            try {
                System.out.println("Checking: " + bookName);

                Thread.sleep(delay);

                if (shouldFail) {
                    throw new RuntimeException("Availability service failed for " + bookName);
                }

                return bookName + " is available";

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Book check was interrupted", e);
            }
        }
    }

    public static void main(String[] args) {

        BookService bookService = new BookService();

        System.out.println("LIBRARY AVAILABILITY CHECKER");

        long startTime = System.currentTimeMillis();


        CompletableFuture<String> book1 =
                CompletableFuture.supplyAsync(() ->
                        bookService.checkAvailability(
                                "Java Programming", 1500, false
                        )
                );


        CompletableFuture<String> book2 =
                CompletableFuture.supplyAsync(() ->
                        bookService.checkAvailability(
                                "Database Management", 2000, false
                        )
                );


        CompletableFuture<String> book3 =
                CompletableFuture.supplyAsync(() ->
                        bookService.checkAvailability(
                                "Computer Networks", 1800, true
                        )
                ).exceptionally(error ->
                        "Computer Networks: Availability check failed"
                );


        CompletableFuture<String> formattedBook1 =
                book1.thenApply(result -> "Book 1: " + result);


        CompletableFuture<String> combinedResults =
                book1.thenCombine(book2,
                        (result1, result2) ->
                                result1 + "\n" + result2
                );


        CompletableFuture<Void> allChecks =
                CompletableFuture.allOf(book1, book2, book3);

        allChecks.join();

        System.out.println("\nBOOK AVAILABILITY RESULTS");

        System.out.println(formattedBook1.join());
        System.out.println("Book 2: " + book2.join());
        System.out.println("Book 3: " + book3.join());

        System.out.println("\nCOMBINED RESULTS");

        System.out.println(combinedResults.join());

        long totalTime = System.currentTimeMillis() - startTime;

        System.out.println("\nTotal Execution Time: " + totalTime + " ms");

        System.out.println("\nLIBRARY CHECK COMPLETED");
    }
}