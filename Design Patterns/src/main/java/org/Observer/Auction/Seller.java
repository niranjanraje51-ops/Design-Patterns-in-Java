package org.Observer.Auction;

public class Seller implements Subscriber{

    private String name;

    public Seller(String name) {
        this.name = name;
    }

    @Override
    public void update(String auctionName, String status) {
        System.out.println("Hey " + this.name + " (Seller) the auction titled - " + auctionName + " has moved to status - " + status);
    }

}
