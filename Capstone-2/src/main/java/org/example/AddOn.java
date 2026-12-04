package org.example;

import Enums.AddOnTypes;
import Enums.PlateSize;

public class AddOn {
    private String name;
    private AddOnTypes type;
    private int quantity;

    // Construstor
    public AddOn(String name, AddOnTypes type, int quantity) {
        this.name = name;
        this.type = type;
        this.quantity = quantity; }


    // Getters and Setters
    public String getName() {
        return name; }
    public void setName(String name) {
        this.name = name; }
    public AddOnTypes getType() {
        return type; }
    public void setType(AddOnTypes type) {
        this.type = type; }
    public int getQuantity() {
        return quantity; }
    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity; }
    }

    public double getPrice(PlateSize size) {return type.getPrice(size) * quantity; }
}
