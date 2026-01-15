package Opgave_2.Model;

/**
 * Represents a gift with a description, price, and an optional giver.
 */
public class Gift {
    private String description;
    private double price;
    private Person giver;

    /**
     * Constructs a new Gift with a description and price.
     * @param description The description of the gift.
     * @param price The price of the gift.
     */
    public Gift(String description, double price) {
        this.description = description;
        this.price = price;
    }

    /**
     * Gets the price of the gift.
     * @return The price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price of the gift.
     * @param price The new price.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Sets the giver of the gift, if it's not already set to the same person.
     * @param person The person who gave the gift.
     */
    protected void setGiver(Person person) {
        if (giver == null || !giver.equals(person)) {
            giver = person;
        }
    }

    /**
     * Gets the giver of the gift.
     * @return The person who gave the gift, or null if no giver is set.
     */
    public Person getGiver() {
        return giver;
    }

    @Override
    public String toString() {
        return description + " - " + price + " kr";
    }
}
