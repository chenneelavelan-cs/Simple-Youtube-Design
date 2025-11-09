package SimpleYoutubeSystem;

public interface User {
    String getId();
    String getEmail();
    String getName();
    void setName(String name);
    NotificationStratergy getNotificationPreference();
    NormalUser setNotificationPreference(NotificationStratergy notificationPreference);
    User convertToPremium();
    boolean isPremiumUser();
    void watchVideo(Video video);
    // private YoutubeChannel channel;

}
