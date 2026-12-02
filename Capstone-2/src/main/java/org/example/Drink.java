package org.example;

public class Drink implements OrderItem {
    private Drinksize size;
    private String flavor;

    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.size = flavor; }

    @Override
    public double getPrice() { return size.getPrice(); }
    @Override
    public String getDetails() { return size + " " + flavor + " - $" + getPrice(); }
}
