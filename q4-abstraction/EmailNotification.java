// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 4
public class EmailNotification extends Notification implements Schedulable {
    
    public EmailNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "Email";
    }
    @Override
    public boolean isValidRecipient(){
        if (getRecipient() == null){
            return false;
        }
        if (getRecipient().indexOf("@") < 0){
            return false;
        }
        if (getRecipient().indexOf(".") < 0 || getRecipient().lastIndexOf(".") < getRecipient().indexOf("@")){
            return false;
        }
        return true;
    }
    @Override
    public double getCost(){
        return 0.0;
    }
    @Override
    public String schedule(String datetime){
        return "Email scheduled for " + getRecipient() + " at " +datetime;
    }
}
