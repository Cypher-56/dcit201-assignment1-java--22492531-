import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;
    
    public NotificationService(){
        notifications = new ArrayList<>();
    }

    public void add(Notification not){
        notifications.add(not);
    }

    public double sendAll(){
        double totalCost = 0.0;

    for(Notification not : notifications){

        System.out.println(not.send());

        if(not.isValidRecipient()){
            totalCost += not.getCost();
        }

    }
    return totalCost;   
}

    public void ScheduleAll(String dateTime){
        
        for(Notification not : notifications){

            if(not.isValidRecipient() && not instanceof Schedulable){

                Schedulable sch = (Schedulable) not;

                System.out.println(sch.schedule(dateTime));
            }
        }
    }

}
