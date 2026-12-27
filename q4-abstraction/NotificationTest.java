// Name: Emmanuel John Quainoo | Student ID: 22483634 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "The faculty meeting will take place tomorrow. "
                + "All students are expected to attend and arrive on time.";

        service.add(new SmsNotification("0241234567", longMessage));
        service.add(new SmsNotification("0241234567", "A".repeat(170)));
        service.add(new EmailNotification("student@example.com", "Your assignment has been received."));
        service.add(new PushNotification("tok_1234567890", "A new notice is available."));
        service.add(new SmsNotification("12345", "This recipient is invalid."));

        System.out.println("=== QUESTION 4: ABSTRACTION TEST ===");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("\nScheduled notifications:");
        service.scheduleAll("2026-12-28 09:00");
    }
}
