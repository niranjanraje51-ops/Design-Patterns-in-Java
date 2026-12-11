package org.Observer.YoutubeChannel;

public class User implements Subscriber{

    private String user;

    public User(String user) {
        this.user = user;
    }

    @Override
    public void update(String videoTitle,String channelName) {
        System.out.println("HEY " + this.user + " New Video is available uploaded by " + channelName + " - " + videoTitle);
    }
}
