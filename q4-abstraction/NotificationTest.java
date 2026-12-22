// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 4
public class NotificationTest {
    public static void main(String[] args) {
        SmsNotification smsNotification = new SmsNotification("0201234567", "Hello, this is a test SMS.");
        PushNotification pushNotification = new PushNotification("tok_1234567890", "Hello, this is a test push notification. Have you received it. If yes send me a reply saying so.");
        EmailNotification emailNotification = new EmailNotification("user123example.com", "Hello, this is a test email notification.");
        EmailNotification validEmailNotification = new EmailNotification("user123@example.com", "Hello, this is a test email notification.");
        SmsNotification longSmsNotification = new SmsNotification("0241234567", "Dear student, this is a reminder that the DCIT 201 assignment is due this Friday. Please make sure your repository is public, your README is complete, and your ZIP is uploaded to Sakai before the deadline.");
        NotificationService notificationService = new NotificationService();
        notificationService.add(smsNotification);
        notificationService.add(pushNotification);
        notificationService.add(emailNotification);
        notificationService.add(validEmailNotification);
        notificationService.add(longSmsNotification);

        double totalCost = notificationService.sendAll();
        System.out.println("Total cost of valid notifications: GHS " + String.format("%.2f", totalCost));
        System.out.println();
        notificationService.scheduleAll("2024-06-15 10:00:00");
    }
}
