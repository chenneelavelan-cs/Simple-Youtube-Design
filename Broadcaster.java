package SimpleYoutubeSystem;

public interface Broadcaster {
    void upload(Video video);
    void subscribe(Subscriber subscriber);
    boolean unsubscribe(Subscriber subscriber);
}
