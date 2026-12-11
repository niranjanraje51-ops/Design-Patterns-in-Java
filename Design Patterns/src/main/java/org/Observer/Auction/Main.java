package org.Observer.Auction;

public class Main {
    public static void main(String[] args) {
        Auction iplAuction = new Auction("Indian Premier League Auction 2027");

        Subscriber seller = new Seller("BCCI");

        Subscriber mi = new Buyer("Mumbai Indians");
        Subscriber rcb = new Buyer("Royal Challengers Bangalore");
        Subscriber dc = new Buyer("Delhi Capitals");

        iplAuction.subscribe(seller);
        iplAuction.subscribe(mi);
        iplAuction.subscribe(rcb);
        iplAuction.subscribe(dc);

        iplAuction.setStatus("ACTIVE :: K. Pollard - 2CR");

        iplAuction.unSubscribe(dc);

        iplAuction.setStatus("ACTIVE :: K. Pollard - 5CR");

        iplAuction.unSubscribe(rcb);

        iplAuction.setStatus("SOLD :: K. Pollard - 10CR");



    }
}
