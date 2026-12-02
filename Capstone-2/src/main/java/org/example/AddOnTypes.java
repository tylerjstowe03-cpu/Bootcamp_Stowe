package org.example;

import java.util.Map;

public enum AddOnTypes {
    //Selections of AddOn's
    EXTRA_MEAT(2.00, 3.50, 5.00),
    PREMIUM_SIDE(1.50, 2.50, 4.00),
    CLASSIC_SIDE(0.00, 0.00, 0.00),
    EXTRA_GRAVY(0.75, 1.00, 1.50),
    EXTRA_CORNBREAD(1.00, 1.50, 2.50);
    private Map<PlateSize, Double> prices;

    AddOnTypes(double smallPrice, double dinnerPrice, double familyPrice) {
        this.prices = Map.of(PlateSize.SMALL_PLATE, smallPrice, PlateSize.DINNER_PLATE, dinnerPrice, PlateSize.FAMILY_PLATE, familyPrice); }

    public double getPrice(PlateSize size) {
        if (size == null || !prices.containsKey(size)) {
            throw new IllegalArgumentException("Invalid plate size.");
        } return prices.get(size); }
}
