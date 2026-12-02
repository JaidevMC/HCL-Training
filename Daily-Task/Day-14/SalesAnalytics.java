import java.util.*;
import java.util.stream.Collectors;

public class SalesAnalytics {

    // Order class
    static class Order {
        private int orderId;
        private String customer;
        private String category;
        private double amount;
        private String status;
        private List<String> products;

        public Order(int orderId, String customer, String category,
                     double amount, String status, List<String> products) {
            this.orderId = orderId;
            this.customer = customer;
            this.category = category;
            this.amount = amount;
            this.status = status;
            this.products = products;
        }

        public int getOrderId() {
            return orderId;
        }

        public String getCustomer() {
            return customer;
        }

        public String getCategory() {
            return category;
        }

        public double getAmount() {
            return amount;
        }

        public String getStatus() {
            return status;
        }

        public List<String> getProducts() {
            return products;
        }
    }

    public static void main(String[] args) {

        // Create 1000 sample orders
        List<Order> orders = generateOrders();

        System.out.println("========== SALES ANALYTICS ==========");
        System.out.println("Total Orders: " + orders.size());

        // 1. Revenue by category using groupingBy and summingDouble
        System.out.println("\n1. REVENUE BY CATEGORY");

        Map<String, Double> revenueByCategory = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCategory,
                        Collectors.summingDouble(Order::getAmount)
                ));

        revenueByCategory.forEach((category, revenue) ->
                System.out.printf("%s: Rs. %.2f%n", category, revenue));

        // 2. Top 3 customers by total purchase amount
        System.out.println("\n2. TOP 3 CUSTOMERS");

        Map<String, Double> customerRevenue = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCustomer,
                        Collectors.summingDouble(Order::getAmount)
                ));

        customerRevenue.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .forEach(entry ->
                        System.out.printf("%s: Rs. %.2f%n",
                                entry.getKey(), entry.getValue()));

        // 3. Partition orders by status
        System.out.println("\n3. ORDERS PARTITIONED BY STATUS");

        Map<Boolean, List<Order>> partitionedOrders = orders.stream()
                .collect(Collectors.partitioningBy(
                        order -> order.getStatus().equals("Completed")
                ));

        System.out.println("Completed Orders: " +
                partitionedOrders.get(true).size());

        System.out.println("Other Orders: " +
                partitionedOrders.get(false).size());

        // 4. Average basket size (average order amount)
        System.out.println("\n4. AVERAGE BASKET SIZE");

        double averageBasketSize = orders.stream()
                .collect(Collectors.averagingDouble(Order::getAmount));

        System.out.printf("Average Order Amount: Rs. %.2f%n",
                averageBasketSize);

        // 5. Comma-joined product list using flatMap and joining
        System.out.println("\n5. PRODUCT LIST");

        String productList = orders.stream()
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .collect(Collectors.joining(", "));

        System.out.println(productList);

        // 6. Filter completed orders
        System.out.println("\n6. COMPLETED ORDER COUNT");

        long completedCount = orders.stream()
                .filter(order -> order.getStatus().equals("Completed"))
                .count();

        System.out.println("Completed Orders: " + completedCount);

        // 7. Map operation: get all order amounts
        System.out.println("\n7. FIRST 5 ORDER AMOUNTS");

        orders.stream()
                .map(Order::getAmount)
                .limit(5)
                .forEach(amount ->
                        System.out.printf("Rs. %.2f%n", amount));

        // 8. Sorted operation: highest order amounts
        System.out.println("\n8. TOP 5 ORDERS BY AMOUNT");

        orders.stream()
                .sorted(Comparator.comparingDouble(Order::getAmount).reversed())
                .limit(5)
                .forEach(order ->
                        System.out.printf("Order %d - Rs. %.2f%n",
                                order.getOrderId(), order.getAmount()));

        // 9. Reduce operation: calculate total revenue
        System.out.println("\n9. TOTAL REVENUE");

        double totalRevenue = orders.stream()
                .map(Order::getAmount)
                .reduce(0.0, Double::sum);

        System.out.printf("Total Revenue: Rs. %.2f%n", totalRevenue);

        // 10. anyMatch operation
        System.out.println("\n10. CHECK CANCELLED ORDERS");

        boolean hasCancelledOrders = orders.stream()
                .anyMatch(order -> order.getStatus().equals("Cancelled"));

        System.out.println("Has Cancelled Orders: " + hasCancelledOrders);

        // 11. toMap Collector
        System.out.println("\n11. ORDER ID AND AMOUNT MAP");

        Map<Integer, Double> orderAmountMap = orders.stream()
                .collect(Collectors.toMap(
                        Order::getOrderId,
                        Order::getAmount
                ));

        orderAmountMap.entrySet().stream()
                .limit(5)
                .forEach(entry ->
                        System.out.println("Order ID: " + entry.getKey()
                                + ", Amount: Rs. " + entry.getValue()));

        // 12. summarizingDouble Collector
        System.out.println("\n12. SALES SUMMARY");

        DoubleSummaryStatistics summary = orders.stream()
                .collect(Collectors.summarizingDouble(Order::getAmount));

        System.out.println("Count: " + summary.getCount());
        System.out.printf("Total: Rs. %.2f%n", summary.getSum());
        System.out.printf("Average: Rs. %.2f%n", summary.getAverage());
        System.out.printf("Minimum: Rs. %.2f%n", summary.getMin());
        System.out.printf("Maximum: Rs. %.2f%n", summary.getMax());

        // 13. Sequential and parallel stream comparison
        System.out.println("\n13. SEQUENTIAL VS PARALLEL STREAM");

        long startSequential = System.nanoTime();

        long sequentialResult = orders.stream()
                .mapToLong(order -> heavyCalculation(order.getOrderId()))
                .sum();

        long endSequential = System.nanoTime();

        long startParallel = System.nanoTime();

        long parallelResult = orders.parallelStream()
                .mapToLong(order -> heavyCalculation(order.getOrderId()))
                .sum();

        long endParallel = System.nanoTime();

        double sequentialTime =
                (endSequential - startSequential) / 1_000_000.0;

        double parallelTime =
                (endParallel - startParallel) / 1_000_000.0;

        System.out.printf("Sequential Time: %.2f ms%n", sequentialTime);
        System.out.printf("Parallel Time: %.2f ms%n", parallelTime);

        System.out.println("Sequential Result: " + sequentialResult);
        System.out.println("Parallel Result: " + parallelResult);

        System.out.println("\n========== ANALYTICS COMPLETED ==========");
    }

    // Generate sample sales data
    public static List<Order> generateOrders() {

        List<Order> orders = new ArrayList<>();

        String[] customers = {
                "Arun", "Ravi", "Priya", "Kumar", "Deepa",
                "Vijay", "Meena", "Rahul", "Anitha", "Suresh"
        };

        String[] categories = {
                "Electronics", "Clothing", "Books", "Furniture"
        };

        String[] statuses = {
                "Completed", "Pending", "Cancelled"
        };

        String[] products = {
                "Laptop", "Mobile", "Mouse", "Keyboard",
                "Shirt", "Jeans", "Java Book", "Notebook",
                "Chair", "Table"
        };

        Random random = new Random(42);

        for (int i = 1; i <= 1000; i++) {

            String customer =
                    customers[random.nextInt(customers.length)];

            String category =
                    categories[random.nextInt(categories.length)];

            String status =
                    statuses[random.nextInt(statuses.length)];

            double amount = 500 + random.nextInt(9500);

            List<String> orderProducts = new ArrayList<>();

            int productCount = 1 + random.nextInt(3);

            for (int j = 0; j < productCount; j++) {
                orderProducts.add(
                        products[random.nextInt(products.length)]
                );
            }

            Order order = new Order(
                    i,
                    customer,
                    category,
                    amount,
                    status,
                    orderProducts
            );

            orders.add(order);
        }

        return orders;
    }

    // CPU-heavy calculation for stream performance comparison
    public static long heavyCalculation(int number) {

        long result = 0;

        for (int i = 1; i <= 5000; i++) {
            result += (long) number * i;
        }

        return result;
    }
}