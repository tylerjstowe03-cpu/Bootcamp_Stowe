package org.example;

import java.util.Map;

public enum PlateSize {

    SMALL_PLATE("Small Plate",8.50),
    DINNER_PLATE("Dinner Plate", 12.50),
    FAMILY_PLATE("Family Plate", 18.50);

    private String name;
    private double price;

    PlateSize(String name, double price) {
        this.name = name;
        this.price = price; }

    public String getName() {
        return name; }
    public double getPrice() {
        return price; }
    @Override
    public String toString() {
        return name; }
}
