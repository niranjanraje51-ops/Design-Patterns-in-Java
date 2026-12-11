package org.Observer.Auction;

import java.util.ArrayList;
import java.util.List;

public class Auction {

    List<Subscriber> auctionSubscribers = new ArrayList<>();

    private String status;
    private String auctionName;

    public Auction(String auctionName) {
        this.auctionName = auctionName;
    }

    public void setStatus(String status) {
        this.status = status;
        notifySubscribers();
    }

    public void subscribe(Subscriber subscriber){
        this.auctionSubscribers.add(subscriber);
    }

    public void unSubscribe(Subscriber subscriber){
        this.auctionSubscribers.remove(subscriber);
    }

    public void notifySubscribers(){
        for(Subscriber subscriber : this.auctionSubscribers){
            subscriber.update(this.auctionName,this.status);
        }
    }

}
