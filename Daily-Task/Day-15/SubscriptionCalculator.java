
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SubscriptionCalculator {

    static class SubscriptionNotFoundException extends RuntimeException {
        public SubscriptionNotFoundException(String message) {
            super(message);
        }
    }

    static class Subscription {
        private int id;
        private String customerName;
        private LocalDate startDate;
        private LocalDate expiryDate;

        public Subscription(int id, String customerName,
                            LocalDate startDate, LocalDate expiryDate) {
            this.id = id;
            this.customerName = customerName;
            this.startDate = startDate;
            this.expiryDate = expiryDate;
        }

        public int getId() {
            return id;
        }

        public String getCustomerName() {
            return customerName;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public LocalDate getExpiryDate() {
            return expiryDate;
        }
    }

    static class SubscriptionService {
        private Map<Integer, Subscription> subscriptions = new HashMap<>();

        public void addSubscription(Subscription subscription) {
            subscriptions.put(subscription.getId(), subscription);
        }

        public Optional<Subscription> findById(int id) {
            return Optional.ofNullable(subscriptions.get(id));
        }

        public Subscription getSubscription(int id) {
            return findById(id).orElseThrow(
                () -> new SubscriptionNotFoundException(
                    "Subscription not found for ID: " + id
                )
            );
        }
    }

    public static void main(String[] args) {

        System.out.println("SUBSCRIPTION CALCULATOR");

        SubscriptionService service = new SubscriptionService();

        Subscription sub1 = new Subscription(
            101,
            "Arun",
            LocalDate.of(2026, 12, 1),
            LocalDate.of(2027, 1, 1)
        );

        Subscription sub2 = new Subscription(
            102,
            "Kumar",
            LocalDate.of(2026, 11, 1),
            LocalDate.of(2026, 12, 5)
        );

        service.addSubscription(sub1);
        service.addSubscription(sub2);

        Optional<String> name = Optional.of("Arun");
        System.out.println("Optional of: " + name.get());

        String customer = null;
        Optional<String> optionalCustomer =
            Optional.ofNullable(customer);

        Optional<String> emptyValue = Optional.empty();
        System.out.println("Optional empty: " + emptyValue.isEmpty());

        Optional<String> upperName =
            service.findById(101)
                   .map(Subscription::getCustomerName)
                   .map(String::toUpperCase);

        System.out.println("Customer name using map: "
                + upperName.orElse("Unknown"));

        Optional<LocalDate> expiry =
            service.findById(101)
                   .flatMap(s -> Optional.of(s.getExpiryDate()));

        System.out.println("Expiry using flatMap: "
                + expiry.orElse(LocalDate.now()));

        String name1 = service.findById(999)
                .map(Subscription::getCustomerName)
                .orElse("Guest");

        System.out.println("orElse: " + name1);

        String name2 = service.findById(999)
                .map(Subscription::getCustomerName)
                .orElseGet(() -> "Default Customer");

        System.out.println("orElseGet: " + name2);

        Subscription subscription = service.getSubscription(101);

        System.out.println("SUBSCRIPTION DETAILS");
        System.out.println("ID: " + subscription.getId());
        System.out.println("Customer: " + subscription.getCustomerName());
        System.out.println("Start Date: " + subscription.getStartDate());
        System.out.println("Expiry Date: " + subscription.getExpiryDate());

        LocalDate today = LocalDate.now();

        long daysRemaining =
                ChronoUnit.DAYS.between(
                    today, subscription.getExpiryDate()
                );

        System.out.println("Today's Date: " + today);
        System.out.println("Days Remaining: " + daysRemaining);

        LocalDate gracePeriodEnd =
                subscription.getExpiryDate().plusDays(7);

        System.out.println("Grace Period End Date: " + gracePeriodEnd);

        if (today.isBefore(subscription.getExpiryDate())) {
            System.out.println("Status: Active");
        } else if (!today.isAfter(gracePeriodEnd)) {
            System.out.println("Status: In Grace Period");
        } else {
            System.out.println("Status: Expired");
        }

        Period period = Period.between(
                subscription.getStartDate(),
                subscription.getExpiryDate()
        );

        System.out.println("Subscription Period: "
                + period.getMonths() + " months and "
                + period.getDays() + " days");

        LocalDateTime appointment =
                LocalDateTime.of(2026, 12, 15, 10, 30);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        System.out.println("Appointment: "
                + appointment.format(formatter));

        LocalDateTime startTime =
                LocalDateTime.of(2026, 12, 2, 9, 0);

        LocalDateTime endTime =
                LocalDateTime.of(2026, 12, 2, 11, 30);

        Duration duration = Duration.between(startTime, endTime);

        System.out.println("Duration: " + duration.toHours()
                + " hours and " + duration.toMinutesPart() + " minutes");

        ZonedDateTime istTime = ZonedDateTime.of(
                2026, 12, 2, 10, 0, 0, 0,
                ZoneId.of("Asia/Kolkata")
        );

        ZonedDateTime utcTime =
                istTime.withZoneSameInstant(ZoneId.of("UTC"));

        System.out.println("IST: " + istTime);
        System.out.println("UTC: " + utcTime);

        try {
            Subscription missing = service.getSubscription(999);
            System.out.println(missing.getCustomerName());
        } catch (SubscriptionNotFoundException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }

        System.out.println("PROGRAM COMPLETED");
    }
}