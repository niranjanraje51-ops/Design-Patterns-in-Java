package org.Observer.YoutubeChannel;

public interface Channel {

    void subscribe(Subscriber subscriber);
    void unsubscribe(Subscriber subscriber);
    void notifyUsers();

    void setVideo(String video);
}
