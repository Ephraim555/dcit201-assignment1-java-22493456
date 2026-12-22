
// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        notifications.add(n);
        System.out.println("Added " + n.getChannel() + " notification for " + n.getRecipient());
    }

    public double sendAll() {
        double totalCost = 0;
        System.out.println("--- Sending " + notifications.size() + " notifications ---");
        for (Notification n : notifications) {
            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
            System.out.println(n.send());
            System.out.println();
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        System.out.println("--- Scheduling notifications for " + dateTime + " ---");
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable nSchedulable) {
                System.out.println(nSchedulable.schedule(dateTime));
            } else {
                System.out.println("Skipped " + n.getChannel() + " to " + n.getRecipient()
                        + ": invalid recipient or channel cannot be scheduled");
            }
        }
    }
}
