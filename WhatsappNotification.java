package SimpleYoutubeSystem;

public class WhatsappNotification implements NotificationStratergy {
    @Override
    public boolean notifyUser(User user, String message) {
        System.out.println("Sending WhatsApp Notification to " + user.getName() + ": " + message);
        return true;
    }
}
