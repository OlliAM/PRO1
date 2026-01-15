package Opgave_2.Model;

import java.util.ArrayList;

/**
 * Represents a person who can receive and give gifts.
 */
public class Person {
    private String name;
    private int age;
    private ArrayList<Gift> receivedGifts;

    /**
     * Constructs a new Person with a name and age.
     * @param name The person's name.
     * @param age The person's age.
     */
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        receivedGifts = new ArrayList<>();
    }

    /**
     * Receives a gift, adding it to the list of received gifts if not already present.
     * @param gift The gift to receive.
     */
    public void receiveGift(Gift gift) {
        if (!receivedGifts.contains(gift)) {
            receivedGifts.add(gift);
        }
    }

    /**
     * Removes a gift from the list of received gifts.
     * @param gift The gift to remove.
     */
    public void removeGift(Gift gift) {
        if (receivedGifts.contains(gift)) {
            receivedGifts.remove(gift);
        }
    }

    /**
     * Calculates the total price of all received gifts.
     * @return The total price.
     */
    public double totalGiftPrice() {
        double totalPrice = 0;
        for (Gift gift : receivedGifts) {
            totalPrice += gift.getPrice();
        }
        return totalPrice;
    }

    /**
     * Gets a list of all unique persons who gave this person a gift.
     * @return A list of gift givers.
     */
    public ArrayList<Person> getGiftGivers() {
        ArrayList<Person> giftGivers = new ArrayList<>();
        for (Gift gift : receivedGifts) {
            Person giftGiver = gift.getGiver();
            if (giftGiver != null && !giftGivers.contains(giftGiver)) {
                giftGivers.add(giftGiver);
            }
        }
        return giftGivers;
    }

    /**
     * Gives a gift to another person.
     * Removes it from this person's received list and sets this person as the giver.
     * @param gift The gift to give.
     * @param receiver The recipient of the gift.
     */
    public void giveGift(Gift gift, Person receiver) {
        gift.setGiver(this);
        if (receivedGifts.contains(gift)) {
            receivedGifts.remove(gift);
        }
        if (!receiver.getReceivedGifts().contains(gift)) {
            receiver.receiveGift(gift);
        }
    }

    /**
     * Sets the age of the person.
     * @param age The new age.
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Returns a copy of the list of received gifts.
     * @return List of received gifts.
     */
    public ArrayList<Gift> getReceivedGifts() {
        return new ArrayList<>(receivedGifts);
    }

    @Override
    public String toString() {
        return name;
    }
}
