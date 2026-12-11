package org.Observer.Auction;

public class Buyer implements Subscriber{

    private String name;

    public Buyer(String name) {
        this.name = name;
    }

    @Override
    public void update(String auctionName, String status) {
        System.out.println("Hey " + this.name + " (Buyer) the auction titled - " + auctionName + " has moved to status - " + status);
    }
}
