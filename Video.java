package SimpleYoutubeSystem;

public class Video {

    private String videoID;
    private String title;
    private String description;
    private YoutubeChannel channel;
    private String visibility; // "public" or "private" 
    private int viewCount;

    public static VideoBuilder getBuilder(String videoID, YoutubeChannel channel) {
        return new VideoBuilder(videoID, channel);
    }

    private Video(String videoID, String title, String description, YoutubeChannel channel, String visibility) { // private constructor to enforce builder usage
        this.videoID = videoID;
        this.title = title;
        this.description = description;
        this.channel = channel;
        this.visibility = visibility;
    }

    // implement builder pattern for optional visibility attribute, title and description
    public String getVideoID() {
        return videoID;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getVisibility() {
        return visibility;
    }

    public YoutubeChannel getChannel() {
        return channel;
    }

    public void watch(User user) {
        System.out.println("User " + user.getName() + " is watching video: " + title);
        viewCount++;
    }

    public int getViewCount() {
        return viewCount;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Video {\n");
        sb.append("  videoID: '").append(videoID).append("',\n");
        sb.append("  title: '").append(title).append("',\n");
        sb.append("  description: '").append(description).append("',\n");
        sb.append("  visibility: '").append(visibility).append("'\n");
        sb.append("  channelId: '").append(channel.getChannelId()).append("'\n");
        sb.append("  channelName: '").append(channel.getName()).append("'\n");
        sb.append("  viewCount: ").append(viewCount).append("\n");
        sb.append("}");
        return sb.toString();
    }

    static class VideoBuilder {
        private String videoID;
        private YoutubeChannel channel;
        private String title;
        private String description;
        private String visibility = "public"; // default visibility

        public VideoBuilder(String videoID, YoutubeChannel channel) {
            this.videoID = videoID;
            this.channel = channel;
        }

        public VideoBuilder setTitle(String title) {
            this.title = title;
            return this;
        }

        public VideoBuilder setDescription(String description) {
            this.description = description;
            return this;
        }

        public VideoBuilder setVisibility(String visibility) {
            this.visibility = visibility;
            return this;
        }

        public VideoBuilder setChannelId(YoutubeChannel channel) {
            this.channel = channel;
            return this;
        }

        public Video build() {
            return new Video(videoID, title, description, channel, visibility);
        }
    };

}
