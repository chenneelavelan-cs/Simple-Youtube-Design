package SimpleYoutubeSystem;

public class UserOptions {
    private Boolean isPremiumUser;
    private NotificationStratergy notificationPreference;

    public UserOptions setPremium(Boolean premium) {
        this.isPremiumUser = premium;
        return this;
    }

    public UserOptions setNotification(NotificationStratergy strategy) {
        this.notificationPreference = strategy;
        return this;
    }

    public Boolean getIsPremiumUser() {
        return isPremiumUser;
    }

    public NotificationStratergy getNotificationPreference() {
        return notificationPreference;
    }
}