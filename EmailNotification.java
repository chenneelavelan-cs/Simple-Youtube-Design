package SimpleYoutubeSystem;

public class EmailNotification implements NotificationStratergy {
    @Override
    public boolean notifyUser(User user, String message) {
        System.out.println("Sending Email Notification to " + user.getEmail() + ": " + message);
        return true;
    }
}
