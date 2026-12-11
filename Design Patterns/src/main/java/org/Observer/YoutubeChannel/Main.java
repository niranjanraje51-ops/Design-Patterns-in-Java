package org.Observer.YoutubeChannel;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Channel tmartn2 = new Youtube("Tmartn2");

        Subscriber subscriber1 = new User("Niranjan");
        Subscriber subscriber2 = new User("Yash");
        Subscriber subscriber3 = new User("Viraj");

        tmartn2.subscribe(subscriber1);
        tmartn2.subscribe(subscriber2);
        tmartn2.subscribe(subscriber3);

        tmartn2.setVideo("GTA 6 : The Beginning");

        tmartn2.unsubscribe(subscriber2);


        tmartn2.setVideo("GTA 6 : Just like Paradise");


    }
}
