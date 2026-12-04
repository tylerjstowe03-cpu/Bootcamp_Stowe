package org.example;

import Enums.AddOnTypes;
import Foods.SignaturePlate;
import Enums.AddOnTypes;
import Enums.PlateSize;
import Enums.EntreeTypes;
import java.util.List;
import java.util.stream.Stream;

public class Menu {
    // Stores and manages all menu items
    private List<AddOn> addOns;
    private List<String> sauces = List.of("Hot Sauce", "Mild Sauce", "Honey Butter", "Brown Gravy", "White Gravy", "Cajun Sauce");
    private List<String> breads = List.of("Cornbread", "Dinner Roll");
    private List<String> drinks = List.of("Sweet Tea", "Lemonade", "Fruit Punch", "Water");
    private List<String> desserts = List.of("Peach Cobbler", "Banana Pudding");

    // Extra Options
    public Menu() {
        addOns = Stream.of(
                createAddOns(AddOnTypes.CLASSIC_SIDE, "Collard Greens", "Cabbage", "Black-Eyed Peas", "Green Beans", "Potato Salad", "Rice & Gravy", "Mashed Potatoes", "Fried Okra", "Cornbread Dressing"),
                createAddOns(AddOnTypes.PREMIUM_SIDE, "Mac & Cheese", "Candied Yams", "Oxtail Rice", "Seafood Dressing"),
                createAddOns(AddOnTypes.EXTRA_MEAT, "Chicken", "Catfish", "Pork Chop", "Meatloaf", "Turkey Wing", "Oxtail"),
                createAddOns(AddOnTypes.EXTRA_GRAVY, "Extra Gravy"),
                createAddOns(AddOnTypes.EXTRA_CORNBREAD, "Extra Cornbread")).flatMap(List::stream).toList();
    }


    private List<AddOn> createAddOns(
            AddOnTypes type, String... names) {
        return Stream.of(names).map(name -> new AddOn(name, type, 1)).toList();
    }

    public List<AddOn> getAddOns() {
        return addOns.stream().map(a -> new AddOn(a.getName(), a.getType(), a.getQuantity())).toList();
    }

    public List<AddOn> getAddOnsByType(AddOnTypes type) {
        return getAddOns().stream().filter(a -> a.getType() == type).toList();
    }

    public List<String> getSauces() {
        return sauces;
    }

    public List<String> getBreads() {
        return breads;
    }

    public List<String> getDrinks() {
        return drinks;
    }

    public List<String> getDesserts() {
        return desserts;
    }

    public List<SignaturePlate> getSignaturePlates() {
        SignaturePlate sundayDinner = new SignaturePlate("Sunday Dinner", PlateSize.DINNER_PLATE, EntreeTypes.SMOTHERED_PORK_CHOPS);

        sundayDinner.addAddOn(new AddOn(
                "Mashed Potatoes", AddOnTypes.CLASSIC_SIDE, 1));
        sundayDinner.addAddOn(new AddOn(
                "Collard Greens", AddOnTypes.CLASSIC_SIDE, 1));
        sundayDinner.addAddOn(new AddOn(
                "Mac & Cheese", AddOnTypes.PREMIUM_SIDE, 1));
        sundayDinner.addSauce("Brown Gravy");
        sundayDinner.setBread("Dinner Roll");
        return List.of(sundayDinner); }
}
