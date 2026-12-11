package org.Observer.YoutubeChannel;

import java.util.ArrayList;
import java.util.List;

public class Youtube implements Channel{

    List<Subscriber> subscribers = new ArrayList<>();
    String video;
    String ytChannelName;

    public Youtube(String ytChannelName) {
        this.ytChannelName = ytChannelName;
    }

    @Override
    public void setVideo(String video){
        this.video = video;
        notifyUsers();
    }

    @Override
    public void subscribe(Subscriber subscriber) {
        this.subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        this.subscribers.remove(subscriber);
    }

    @Override
    public void notifyUsers() {
        for(Subscriber subscriber : this.subscribers){
            subscriber.update(this.video,this.ytChannelName);
        }
    }
}
