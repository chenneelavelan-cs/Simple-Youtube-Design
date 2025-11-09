package SimpleYoutubeSystem;

import java.util.ArrayList;

public class YoutubeSystem {
    
    private static YoutubeSystem instance = null;
    private YoutubeSystem() {};

    private ArrayList<User> users = new ArrayList<User>();
    private ArrayList<YoutubeChannel> channels = new ArrayList<YoutubeChannel>();

    public static YoutubeSystem getInstance() {
        if (instance == null) {
            instance = new YoutubeSystem();
        }
        return instance;
    }

    public User createUser(String name, String email, UserOptions options) {
        String userId = generateIdForUser();
        User user = new NormalUser(userId, name, email);

        NotificationStratergy notificationPreference = options.getNotificationPreference();
        if (notificationPreference != null) {
            user = user.setNotificationPreference(notificationPreference);
        }

        Boolean isPremiumUser = options.getIsPremiumUser();
        if (Boolean.TRUE.equals(isPremiumUser)) {
            user = user.convertToPremium();
        }

        users.add(user);
        return user;
    }


    public User createUser(String name, String email) {
        UserOptions options = new UserOptions().setPremium(false).setNotification(new AllNotification());
        return createUser(name, email, options);
    }

    public Boolean deleteUser(String userId) {

        if (users.isEmpty()) {
            System.out.println("No Users Exist.");
            return false;
        };

        User userToRemove = getUser(userId);

        if (userToRemove == null) {
            System.out.println("User with userId: " + userId + " Doesn't Exist.");
            return false;
        }

        // unsubscribe from all channels
        for (YoutubeChannel channel : channels) {
            channel.unsubscribe((Subscriber) userToRemove);
        }

        // check if user owns any channels
        ArrayList<YoutubeChannel> channelsToRemove = new ArrayList<YoutubeChannel>();
        for (YoutubeChannel channel : channels) {
            if (channel.getCreator().getId().equals(userId)) {
                channelsToRemove.add(channel);
            }
        }

        channels.removeAll(channelsToRemove);
        users.remove(userToRemove);
        return true;
    }

    public boolean convertUserToPremium(String userId) {
        User user = getUser(userId);

        if (user == null) {
            System.out.println("No Users Exist.");
            return false;
        }

        user.convertToPremium();
        return true;
    }

    public User getUser(String userId) {
        for (User u: users) {
            if (u.getId().equals(userId)) {
                return u;
            }
        }

        return null;
    }

    public YoutubeChannel createYoutubeChannel(User user, String channelName, String description) {
        String channelId = generateIdForChannel();
        YoutubeChannel youtubeChannel = new YoutubeChannel(channelId, channelName, description, user);
        channels.add(youtubeChannel);
        return youtubeChannel;
    }

    public YoutubeChannel getYoutubeChannel(String channelId) {
        for (YoutubeChannel c: channels) {
            if (c.getChannelId().equals(channelId)) {
                return c;
            }
        }

        return null;
    }

    public void subscribeChannel(User user, YoutubeChannel channel) {
        channel.subscribe((Subscriber) user);
    }

    public boolean unsubscribeChannel(User user, YoutubeChannel channel) {
        return channel.unsubscribe((Subscriber) user);
    }

    public ArrayList<User> getAllUserDetails() {
        return this.users;
    }

    public ArrayList<YoutubeChannel> getAllChannels() {
        return this.channels;
    }

    public ArrayList<Video> getAllVideos() {
        ArrayList<Video> allVideos = new ArrayList<Video>();
        for (YoutubeChannel channel : channels) {
            allVideos.addAll(channel.getVideos());
        }
        return allVideos;
    }

    public Video uploadVideoToChannel(YoutubeChannel channel, String title, String description, String visibility) {
        String videoId = generateIdForVideo();
        Video video = Video.getBuilder(videoId, channel)
                          .setTitle(title)
                          .setDescription(description)
                          .setVisibility(visibility)
                          .build();
        
        channel.upload(video);
        return video;
    }

    public Video getVideo(String videoId) {
        for (Video video : getAllVideos()) {
            if (video.getVideoID().equals(videoId)) {
                return video;
            }
        }
        return null;
    }

    private String generateIdForUser() {
        return "User-" + (users.size() + 1);
    }

    private String generateIdForChannel() {
        return "Channel-" + (channels.size() + 1);
    }

    private String generateIdForVideo() {
        return "Video-" + (getAllVideos().size() + 1);
    }
}
