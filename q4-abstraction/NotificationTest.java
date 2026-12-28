// Name: Yasmin Jaafar
// Student ID: 22433093 
// Question: 4 - Abstraction

import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Your campus card is ready."));

        StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 161; i++) {
            longMessage.append('A');
        }
        service.add(new SmsNotification("0241234567", longMessage.toString()));

        service.add(new EmailNotification("student@example.com", "Your registration is confirmed."));

        service.add(new PushNotification("tok_device1234", "You have a new campus update."));

        double totalCost = service.sendAll();
        System.out.printf(Locale.ROOT, "%nTotal cost: GHS %.2f%n", totalCost);

        System.out.println("\nScheduling valid notifications:");
        service.scheduleAll("Monday 9:00 AM");
    }
}