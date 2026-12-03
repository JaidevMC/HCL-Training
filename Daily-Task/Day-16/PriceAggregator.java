
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class PriceAggregator {

    static class PriceSupplier {

        private String name;
        private double price;
        private int delay;
        private boolean shouldFail;

        public PriceSupplier(String name, double price, int delay, boolean shouldFail) {
            this.name = name;
            this.price = price;
            this.delay = delay;
            this.shouldFail = shouldFail;
        }

        public double getPrice() throws InterruptedException {

            System.out.println(name + " is fetching price...");

            Thread.sleep(delay);

            if (shouldFail) {
                throw new RuntimeException(name + " is unavailable");
            }

            System.out.println(name + " returned Rs. " + price);

            return price;
        }
    }

    public static void main(String[] args) throws Exception {

        PriceSupplier supplier1 =
                new PriceSupplier("Supplier A", 1200, 1500, false);

        PriceSupplier supplier2 =
                new PriceSupplier("Supplier B", 1150, 2000, false);

        PriceSupplier supplier3 =
                new PriceSupplier("Supplier C", 1250, 1800, true);

        System.out.println("PRICE AGGREGATOR");


        System.out.println("\n1. SEQUENTIAL EXECUTION");

        long startTime = System.currentTimeMillis();

        try {
            double price1 = supplier1.getPrice();
            double price2 = supplier2.getPrice();
            double price3 = supplier3.getPrice();

            System.out.println("Prices: " + price1 + ", " + price2 + ", " + price3);

        } catch (Exception e) {
            System.out.println("Sequential error: " + e.getMessage());
        }

        long sequentialTime = System.currentTimeMillis() - startTime;

        System.out.println("Sequential Time: " + sequentialTime + " ms");


        System.out.println("\n2. EXECUTOR SERVICE AND CALLABLE");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        startTime = System.currentTimeMillis();

        try {
            Callable<Double> task1 = () -> supplier1.getPrice();
            Callable<Double> task2 = () -> supplier2.getPrice();
            Callable<Double> task3 = () -> supplier3.getPrice();

            Future<Double> future1 = executor.submit(task1);
            Future<Double> future2 = executor.submit(task2);
            Future<Double> future3 = executor.submit(task3);

            try {
                System.out.println("Supplier A: Rs. " + future1.get());
            } catch (ExecutionException e) {
                System.out.println("Supplier A failed: " + e.getCause().getMessage());
            }

            try {
                System.out.println("Supplier B: Rs. " + future2.get());
            } catch (ExecutionException e) {
                System.out.println("Supplier B failed: " + e.getCause().getMessage());
            }

            try {
                System.out.println("Supplier C: Rs. " + future3.get());
            } catch (ExecutionException e) {
                System.out.println("Supplier C failed: " + e.getCause().getMessage());
            }

        } finally {
            executor.shutdown();
        }

        long executorTime = System.currentTimeMillis() - startTime;

        System.out.println("ExecutorService Time: " + executorTime + " ms");


        System.out.println("\n3. COMPLETABLE FUTURE");

        startTime = System.currentTimeMillis();

        CompletableFuture<Double> futureA =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return supplier1.getPrice();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });

        CompletableFuture<Double> futureB =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return supplier2.getPrice();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });

        CompletableFuture<Double> futureC =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return supplier3.getPrice();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }).exceptionally(error -> {
                    System.out.println("Supplier C failed. Using default price.");
                    return 0.0;
                });

        CompletableFuture<Double> discountedPrice =
                futureA.thenApply(price -> price - 100);

        CompletableFuture<Double> combinedPrice =
                futureA.thenCombine(futureB, (price1, price2) -> price1 + price2);

        CompletableFuture<Void> allSuppliers =
                CompletableFuture.allOf(futureA, futureB, futureC);

        allSuppliers.join();

        System.out.println("Supplier A: Rs. " + futureA.join());
        System.out.println("Supplier B: Rs. " + futureB.join());
        System.out.println("Supplier C: Rs. " + futureC.join());

        System.out.println("Discounted Supplier A Price: Rs. " + discountedPrice.join());
        System.out.println("Combined A and B Price: Rs. " + combinedPrice.join());

        long completableTime = System.currentTimeMillis() - startTime;

        System.out.println("CompletableFuture Time: " + completableTime + " ms");


        System.out.println("\n4. TIMING COMPARISON");

        System.out.println("Sequential: " + sequentialTime + " ms");
        System.out.println("ExecutorService: " + executorTime + " ms");
        System.out.println("CompletableFuture: " + completableTime + " ms");

        System.out.println("\nPROGRAM COMPLETED");
    }
}