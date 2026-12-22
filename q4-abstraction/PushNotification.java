// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 4
public class PushNotification extends Notification{
    public PushNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "Push";
    }
    @Override
    public boolean isValidRecipient(){
        if (getRecipient() == null){
            return false;
        }
        if (!getRecipient().startsWith("tok_")){
            return false;
        }
        if (getRecipient().length() < 12){
            return false;
        }
        return true;
    }
    @Override
    public double getCost(){
        return 0.0;
    }
}