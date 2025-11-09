package SimpleYoutubeSystem;

import java.util.ArrayList;

public class YoutubeChannel implements Broadcaster {

    private String channelId;
    private String name;
    private String description;
    private User creator;

    private ArrayList<Subscriber> subscribers = new ArrayList<Subscriber>();
    private ArrayList<Video> videos = new ArrayList<Video>();

    public YoutubeChannel(String channelId, String name, String description, User creator) {
        this.channelId = channelId;
        this.name = name;
        this.description = description;
        this.creator = creator;
    }

    // Getters and Setters

    public String getChannelId() {
        return channelId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getCreator() {
        return creator;
    }

    public void setCreator(User creator) {
        this.creator = creator;
    }

    public void upload(Video video) {
        // Notify all subscribers about the new video
        videos.add(video);
        
        if (video.getVisibility().equals("private")) {
            System.out.println("Uploaded private video. No notifications sent.");
            return;
        }

        if (subscribers.isEmpty()) {
            return;
        }

        for (Subscriber subscriber : subscribers) {
            subscriber.update(video);
        }
    }

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public boolean unsubscribe(Subscriber subscriber) {
        return subscribers.remove(subscriber);
    }

    public ArrayList<Video> getVideos() {
        return videos;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nYoutubeChannel Details:\n");
        sb.append("ID: ").append(channelId).append("\n");
        sb.append("Name: ").append(name).append("\n");
        sb.append("Description: ").append(description).append("\n");
        sb.append("Creator: ").append(creator).append("\n");

        // print all video titles
        sb.append("Videos: \n");
        if (videos.isEmpty()) {
            sb.append("No Videos Uploaded Yet.\n");
        } else {
            for (Video video : videos) {
                sb.append(" - ").append(video.getTitle()).append("\n");
            }
        }
        sb.append("\n");

        // print all subscriber names
        if (subscribers.isEmpty()) {
            sb.append("No Subscribers Yet.\n");
            return sb.toString();
        }
        sb.append("Subscribers: \n");
        for (Subscriber subscriber : subscribers) {
            sb.append(" - ").append(((User) subscriber).getName()).append("\n");
        }
        sb.append("\n");
        
        return sb.toString();
    }
}
