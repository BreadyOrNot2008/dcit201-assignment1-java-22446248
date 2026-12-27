// Name: Brendan Agyeman Dapaah | Student ID: 22446248 | Question: Q4
import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(185);
        service.add(new SmsNotification("0241112233", longSms));
        service.add(new SmsNotification("12345", "Invalid SMS"));
        service.add(new EmailNotification("student@ug.edu.gh", "Registration opens Monday."));
        service.add(new PushNotification("tok_device_998877", "New DCIT 201 slides posted."));

        double total = service.sendAll();
        System.out.printf(Locale.US, "Total Cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-28 08:00");
    }
}