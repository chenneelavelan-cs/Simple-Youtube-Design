package SimpleYoutubeSystem;

public class AllNotification implements NotificationStratergy {
    @Override
    public boolean notifyUser(User user, String message) {
        EmailNotification emailNotification = new EmailNotification();
        SMSNotification smsNotification = new SMSNotification();
        WhatsappNotification whatsappNotification = new WhatsappNotification();

        boolean isEmailSent = emailNotification.notifyUser(user, message);
        boolean isSMSSent = smsNotification.notifyUser(user, message);
        boolean isWhatsAppSent = whatsappNotification.notifyUser(user, message);

        return isEmailSent && isSMSSent && isWhatsAppSent;
    }
}
