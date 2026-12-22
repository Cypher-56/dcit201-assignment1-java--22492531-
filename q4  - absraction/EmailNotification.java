public class EmailNotification extends Notification implements Schedulable{
    
    public EmailNotification(String recipient, String message){

        super(recipient, message);

    }

    @Override
    public String getChannel(){
        return "Email";
    }

    @Override
    public boolean isValidRecipient(){
        String email = getRecipient();

        int m = email.indexOf("@");
        int n = email.indexOf(".", m + 1);

        return m != -1 && n != -1;
    }

    @Override
    public double getCost(){
        return 0.0;
    }

    @Override
    public String schedule(String dateTime){
        return "Email scheduled for " + dateTime;
    }

}
