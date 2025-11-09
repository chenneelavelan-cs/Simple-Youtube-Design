package SimpleYoutubeSystem;

public class NormalUser implements User, Subscriber {

    private String id;
    private String name;
    private String email;
    private NotificationStratergy notificationPreference;
    private boolean isPremiumUser;
    
    public NormalUser(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.notificationPreference = null; // new AllNotification();
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public NotificationStratergy getNotificationPreference() {
        return notificationPreference;
    }

    public NormalUser setNotificationPreference(NotificationStratergy notificationPreference) {
        this.notificationPreference = notificationPreference;
        return this;
    }

    public boolean isPremiumUser() {
        return isPremiumUser;
    }

    public NormalUser convertToPremium() {
        isPremiumUser = true;
        return this;
    }

    public void watchVideo(Video video) {
        if (video.getVisibility().equals("private")) {
            System.out.println("❌ Cannot watch private video: " + video.getTitle());
            return;
        }

        if (!isPremiumUser) {
            System.out.println("🔔 Ad: This is an advertisement before your video.");
            System.out.println("⚠️ Upgrade to Premium to watch videos without ads.");
        }

        video.watch(this);
    }

    public void update(Video video) {
        String creatorName = video.getChannel().getName();
        String message = "User " + name + " gets Notified -> New video uploaded: " + video.getTitle() + " from creator: " + creatorName;
        if (notificationPreference != null) {
            notificationPreference.notifyUser(this, message);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("User {\n");
        sb.append("  id: '").append(id).append("',\n");
        sb.append("  name: '").append(name).append("',\n");
        sb.append("  email: '").append(email).append("',\n");
        sb.append("  notificationPreference: ").append(notificationPreference != null ? notificationPreference.getClass().getSimpleName() : "None").append(",\n");
        sb.append("  isPremiumUser: ").append(isPremiumUser).append("\n");
        sb.append("}");
        return sb.toString();
    }
}
