package SimpleYoutubeSystem;

public class SMSNotification implements NotificationStratergy {
    @Override
    public boolean notifyUser(User user, String message) {
        System.out.println("Sending SMS Notification to " + user.getName() + ": " + message);
        return true;
    }
    
}
