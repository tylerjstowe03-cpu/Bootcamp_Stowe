package org.example;

import Enums.DessertSize;
import Enums.DrinkSize;
import Enums.EntreeTypes;
import Enums.PlateSize;
import Foods.Drink;
import Foods.SoulFoodPlate;
import Foods.Dessert;
import Foods.SignaturePlate;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private static Scanner scanner = new Scanner(System.in);
    private static Menu menu;
    private static ReceiptPrinter receiptPrinter = new ReceiptPrinter();

    public UserInterface(Scanner scanner, Menu menu, ReceiptPrinter receiptPrinter) {
        this.scanner = scanner;
        this.menu = menu;
        this.receiptPrinter = receiptPrinter;
    }
    private static Order currentOrder;

    private static final String DIVIDER =
            "============================================";

    private static final String SEPARATOR =
            "--------------------------------------------";

    public void Interface() {
        boolean running = true;
        while (running) {
            display();
            String choice = scanner.nextLine().trim().toUpperCase();

            switch (choice) {
                case "O":
                    currentOrder = new Order();
                    orderScreen();
                    break;
                case "X":
                    System.out.println("Thank you for visiting, See you later!");
                    return;
                default:
                    System.out.println("Invalid Option, Please try again!"); }
        }
    }

    private static void display() {
        System.out.println("========================================");
        System.out.println("      Welcome to Skillet & Soul");
        System.out.println("========================================");
        System.out.println("O) New Order");
        System.out.println("X) Exit");
    }

    public static void orderScreen() {
        while (currentOrder != null) {

            System.out.println("========================================");
            System.out.println("              ORDER SCREEN");
            System.out.println("========================================");

            if (currentOrder.isEmpty()) {
                System.out.println("Your order is currently empty.");
            } else {
                System.out.println(currentOrder.getDetails());
                System.out.printf("Order Total: $%.2f%n", currentOrder.getTotal());
            }

            System.out.println("----------------------------------------");
            System.out.println("1) Add Plate");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Dessert");
            System.out.println("4) Checkout");
            System.out.println("5) Add Signature Plate");
            System.out.println("0) Cancel Order");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addPlate();
                case "2" -> addDrink();
                case "3" -> addDessert();
                case "4" -> checkout();
                case "5" -> addSignaturePlate();
                case "0" -> cancelOrder();
                default -> System.out.println("Invalid Option, Please try again!");
            }
        }
    }

    private static void addPlate() {
        System.out.println("=========== ADD PLATE ===========");

        Arrays.stream(PlateSize.values()).forEach(size -> System.out.printf("%d) %s - $%.2f%n", size.ordinal() + 1, size.getName(), size.getPrice()));

        String sizeChoice = scanner.nextLine().trim();
        PlateSize size;
        switch (sizeChoice) {
            case "1" -> size = PlateSize.SMALL_PLATE;
            case "2" -> size = PlateSize.DINNER_PLATE;
            case "3" -> size = PlateSize.FAMILY_PLATE;
            default -> {
                System.out.println("Invalid Plate Size!");
                return;
            }
        }
        System.out.println("=========== SELECT ENTREE ===========");

        Arrays.stream(EntreeTypes.values()).forEach(entree -> System.out.println((entree.ordinal() + 1) + ") " + entree.name().replace("_", " ")));
        String entreeChoice = scanner.nextLine().trim();
        EntreeTypes entree;

        switch (entreeChoice) {
            case "1" -> entree = EntreeTypes.FRIED_CHICKEN;
            case "2" -> entree = EntreeTypes.SMOTHERED_PORK_CHOPS;
            case "3" -> entree = EntreeTypes.FRIED_CATFISH;
            case "4" -> entree = EntreeTypes.MEATLOAF;
            default -> {
                System.out.println("Invalid Entree Selection!");
                return;
            }
        }
        SoulFoodPlate plate = new SoulFoodPlate(size, entree);
        List<AddOn> addOns = menu.getAddOns();

        // AddOn's
        while (true) {
            System.out.println("=========== SELECT ADD-ONS ===========");
            addOns.stream().forEach(addOn -> System.out.printf("%d) %s - $%.2f%n",
                    addOns.indexOf(addOn) + 1, addOn.getName(), addOn.getPrice(size)));
            System.out.println("0) Finish Selecting Add-Ons");

            String addOnChoice = scanner.nextLine().trim();
            if (addOnChoice.equals("0")) {
                break;
            }

            try {
                int choice = Integer.parseInt(addOnChoice);
                if (choice >= 1 && choice <= addOns.size()) {
                    AddOn selected = addOns.get(choice - 1);
                    plate.addAddOn(new AddOn(
                            selected.getName(),
                            selected.getType(),
                            1));
                    System.out.println(selected.getName() + " added!");
                } else {
                    System.out.println("Invalid Add-On Selection!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
        List<String> sauces = menu.getSauces();

        while (true) {
            System.out.println("=========== SELECT SAUCES ===========");

            sauces.stream().forEach(sauce -> System.out.println((sauces.indexOf(sauce) + 1) + ") " + sauce));

            System.out.println("0) Finish Selecting Sauces");

            String sauceChoice = scanner.nextLine().trim();
            if (sauceChoice.equals("0")) {
                break;
            }

            switch (sauceChoice) {
                case "1" -> plate.addSauce(sauces.get(0));
                case "2" -> plate.addSauce(sauces.get(1));
                case "3" -> plate.addSauce(sauces.get(2));
                case "4" -> plate.addSauce(sauces.get(3));
                case "5" -> plate.addSauce(sauces.get(4));
                case "6" -> plate.addSauce(sauces.get(5));
                default -> System.out.println("Invalid Sauce Selection!");
            }
        }
        System.out.println("=========== SELECT BREAD ===========");

        List<String> breads = menu.getBreads();
        breads.stream().forEach(bread -> System.out.println((breads.indexOf(bread) + 1) + ") " + bread));
        System.out.println("0) No Bread");

        String breadChoice = scanner.nextLine().trim();
        switch (breadChoice) {
            case "1" -> plate.setBread(breads.get(0));
            case "2" -> plate.setBread(breads.get(1));
            case "0" -> plate.setBread("None");
            default -> {
                System.out.println("Invalid Bread Selection!");
                return;
            }
        }
        currentOrder.addItem(plate);
        System.out.println("Plate successfully added!");
    }

    private static void addDrink() {
        System.out.println("=========== ADD DRINK ===========");
        List<String> drinks = menu.getDrinks();
        drinks.stream().forEach(System.out::println);

        System.out.print("Enter Drink Flavor: ");

        String input = scanner.nextLine().trim();
        String flavor = drinks.stream().filter(drink -> drink.equalsIgnoreCase(input)).findFirst().orElse(null);
        if (flavor == null) {
            System.out.println("Invalid Drink Selection!");
            return; }
        Arrays.stream(DrinkSize.values()).forEach(size -> System.out.printf("%d) %s - $%.2f%n",
                size.ordinal() + 1,
                size.name(),
                size.getPrice()));

        String choice = scanner.nextLine().trim();

        DrinkSize size;
        switch (choice) {
            case "1" -> size = DrinkSize.SMALL;
            case "2" -> size = DrinkSize.MEDIUM;
            case "3" -> size = DrinkSize.LARGE;
            default -> {
                System.out.println("Invalid Size!");
                return;
            }
        }
        Drink drink = new Drink(size, flavor);
        currentOrder.addItem(drink);
        System.out.println("Drink has been added!");
    }

    private static void addDessert() {
        System.out.println("=========== ADD DESSERT ===========");
        List<String> desserts = menu.getDesserts();
        desserts.stream().forEach(System.out::println);

        System.out.print("Enter Dessert Type: ");

        String input = scanner.nextLine().trim();
        String type = desserts.stream().filter(dessert -> dessert.equalsIgnoreCase(input)).findFirst().orElse(null);
        if (type == null) {
            System.out.println("Invalid Dessert Selection!");
            return; }

        Arrays.stream(DessertSize.values()).forEach(size -> System.out.printf("%d) %s - $%.2f%n",
                size.ordinal() + 1,
                size.name(),
                size.getPrice()));

        String choice = scanner.nextLine().trim();
        DessertSize size;
        switch (choice) {
            case "1" -> size = DessertSize.SMALL;
            case "2" -> size = DessertSize.MEDIUM;
            case "3" -> size = DessertSize.LARGE;
            default -> {
                System.out.println("Invalid Size!");
                return; }
        }
        Dessert dessert = new Dessert(size, type);
        currentOrder.addItem(dessert);

        System.out.println("Dessert has been added!"); }

    private static void checkout() {
        if (currentOrder.isEmpty()) {
            System.out.println("Your order is empty.");
            return; }


        System.out.println("=========== CHECKOUT ===========");
        System.out.println(currentOrder.getDetails());
        System.out.printf("Order Total: $%.2f%n", currentOrder.getTotal());

        System.out.println("1) Confirm Order");
        System.out.println("0) Cancel Order");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1" -> {
                if (receiptPrinter.printReceipt(currentOrder)) {
                    System.out.println("Thank you for your purchase!");
                    currentOrder = null; }
            }
            case "0" -> cancelOrder();
            default -> System.out.println("Invalid Option!"); }
    }

    private static void addSignaturePlate() {
        System.out.println("=========== SIGNATURE PLATES ===========");
        List<SignaturePlate> signaturePlates = menu.getSignaturePlates();

        signaturePlates.stream().forEach(plate -> System.out.printf( "%d) %s - $%.2f%n",
                        signaturePlates.indexOf(plate) + 1, plate.getName(), plate.getPrice()));
        System.out.println("0) Go Back");
        System.out.println("\n" + SEPARATOR);
        System.out.print("Select your signature plate: ");

        String choice = scanner.nextLine().trim();
        SignaturePlate plate;
        switch (choice) {
            case "1" -> plate = signaturePlates.get(0);
            case "0" -> {
                return; }
            default -> {
                System.out.println("Invalid Signature Plate!");
                return; }
        }
        while (true) {
            System.out.println("=========== CUSTOMIZE PLATE ===========");
            System.out.println(plate.getDetails());
            System.out.println("\n" + SEPARATOR);
            System.out.println("          CUSTOMIZATION OPTIONS");
            System.out.println(SEPARATOR + "\n");

            System.out.println("1) Add Add-On");
            System.out.println("2) Remove Add-On");
            System.out.println("3) Add Sauce");
            System.out.println("4) Remove Sauce");
            System.out.println("5) Add Plate to Order");
            System.out.println("0) Cancel");

            System.out.println("\n" + SEPARATOR);
            System.out.print("Enter your selection: ");

            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> {
                    System.out.println("\n" + DIVIDER);
                    System.out.println("              AVAILABLE ADD-ONS");
                    System.out.println(DIVIDER + "\n");
                    List<AddOn> addOns = menu.getAddOns();

                    addOns.stream().forEach(addOn -> System.out.printf("%s - $%.2f%n",
                                    addOn.getName(), addOn.getPrice(plate.getSize())));
                    System.out.print("Enter Add-On Name: ");
                    System.out.println("\n" + SEPARATOR);
                    System.out.print("Enter Add-On Name: ");

                    String input = scanner.nextLine().trim();
                    AddOn selected = addOns.stream().filter(addOn -> addOn.getName().equalsIgnoreCase(input)).findFirst().orElse(null);
                    if (selected != null) {
                        plate.addAddOn(selected);
                        System.out.println("\n" + SEPARATOR);
                        System.out.println("Add-On successfully added!");
                        System.out.println(SEPARATOR);
                    } else {
                        System.out.println("Invalid Add-On!"); }
                }
                case "2" -> {
                    System.out.println("\n" + DIVIDER);
                    System.out.println("              REMOVE ADD-ON");
                    System.out.println(DIVIDER + "\n");
                    System.out.print("Enter Add-On to Remove: ");

                    String input = scanner.nextLine().trim();
                    plate.removeAddon(input); }
                case "3" -> {
                    System.out.println("\n" + DIVIDER);
                    System.out.println("              AVAILABLE SAUCES");
                    System.out.println(DIVIDER + "\n");
                    List<String> sauces = menu.getSauces();
                    sauces.stream().forEach(System.out::println);
                    System.out.println("\n" + SEPARATOR);
                    System.out.print("Enter Sauce Name: ");

                    String input = scanner.nextLine().trim();
                    String sauce = sauces.stream().filter(s -> s.equalsIgnoreCase(input)).findFirst().orElse(null);
                    if (sauce != null) {
                        plate.addSauce(sauce);
                        System.out.println("Sauce successfully added!");
                    } else {
                        System.out.println("Invalid Sauce!"); }
                }
                case "4" -> {
                    System.out.println("\n" + DIVIDER);
                    System.out.println("               REMOVE SAUCE");
                    System.out.println(DIVIDER + "\n");

                    System.out.print("Enter Sauce to Remove: ");
                    String input = scanner.nextLine().trim();
                    plate.removeSauce(input); }
                case "5" -> {
                    currentOrder.addItem(plate);
                    System.out.println("\n" + DIVIDER);
                    System.out.println("Signature Plate successfully added!");
                    System.out.println(DIVIDER);
                    return; }
                case "0" -> {
                    System.out.println("\n" + SEPARATOR);
                    System.out.println("Signature Plate cancelled.");
                    System.out.println(SEPARATOR);
                    return; }

                default -> System.out.println("Invalid Option!"); }
        }
    }

    private static void cancelOrder() {
        currentOrder = null;
        System.out.println("Your order has been cancelled."); }


}
