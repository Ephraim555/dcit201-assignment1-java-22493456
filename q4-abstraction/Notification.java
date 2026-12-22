// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 4
public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    private String shortMessage(String message) {
        if (message.length() <= 30) {
            return message;
        } else {
            return message.substring(0, 30) + "...";
        }
    }

    public final String send(){
        if(!isValidRecipient()){
            return "Failed to send " + getChannel() + " to " + getRecipient() + ": invalid recipient";
        }
        return "Sent successfully!\n" + "Channel: " + getChannel() + "\n" + "Recipient: " + getRecipient() + "\n"+ "Message: " + shortMessage(message) + "\n" +"Cost: GHS " + String.format("%.2f", getCost());
    }
}
