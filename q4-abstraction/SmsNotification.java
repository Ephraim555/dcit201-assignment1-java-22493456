// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message){
        super(recipient, message);
    }


    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public String schedule(String dateTime){
        return "SMS scheduled for " + getRecipient()+ " at " + dateTime;
    }
    @Override
    public boolean isValidRecipient(){
        if (getRecipient() == null){
            return false;
        } 
        if(getRecipient().length() != 10){
            return false;
        } 
        if (getRecipient().charAt(0) != '0'){
            return false;
        } 
        for (char p : getRecipient().toCharArray()){
            if (!Character.isDigit(p)){
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost(){
        double wordCount = getMessage().length() / 160.0;
        return Math.ceil(wordCount) * 0.05; 
    }
    
    
}

