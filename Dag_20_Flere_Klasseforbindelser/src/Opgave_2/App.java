package Opgave_2;

import Opgave_2.Model.Gift;
import Opgave_2.Model.Person;

public class App {
    public static void main(String[] args) {
        Person p1 = new Person("Oliver", 28);
        Person p2 = new Person("Morten", 100);
        Person p3 = new Person("Victor", 45);
        Gift g1 = new Gift("gay", 200);
        Gift g2 = new Gift("not gay", 40);
        Gift g3 = new Gift("Maybe gay", 10000);
        p2.giveGift(g2, p1);
        p2.giveGift(g1, p1);
        p3.giveGift(g3,p1);

        System.out.println("p1: " + p1);
        System.out.println("p1 gifts: " + p1.getReceivedGifts());
        System.out.println("p1 gift givers: " + p1.getGiftGivers());

        System.out.println("p2: " + p2);
        System.out.println("p2 gifts: " + p2.getReceivedGifts());
        System.out.println("p2 gift givers: " + p2.getGiftGivers());

        System.out.println("p3: " + p3);
        System.out.println("p3 gifts: " + p3.getReceivedGifts());
        System.out.println("p3 gift givers: " + p3.getGiftGivers());

        p1.giveGift(g3,p2);

        System.out.println("p1: " + p1);
        System.out.println("p1 gifts: " + p1.getReceivedGifts());
        System.out.println("p1 gift givers: " + p1.getGiftGivers());

        System.out.println("p2: " + p2);
        System.out.println("p2 gifts: " + p2.getReceivedGifts());
        System.out.println("p2 gift givers: " + p2.getGiftGivers());

        System.out.println("p3: " + p3);
        System.out.println("p3 gifts: " + p3.getReceivedGifts());
        System.out.println("p3 gift givers: " + p3.getGiftGivers());
    }
}
