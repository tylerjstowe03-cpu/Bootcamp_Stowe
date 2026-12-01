package org.example;

import java.awt.*;
import java.util.Locale;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Menu menu = new Menu();
    private ReceiptPrinter receiptPrinter = new ReceiptPrinter();

    public UserInterface(Scanner scanner, Menu menu, ReceiptPrinter receiptPrinter) {
        this.scanner = scanner;
        this.menu = menu;
        this.receiptPrinter = receiptPrinter; }

    private Order currentOrder;

    public void Interface() {
        boolean running = true;
        while (running) {
            display();
            String choice = scanner.nextLine().trim().toUpperCase();

            switch (choice) {
                case "O":
                    currentOrder = new Order();
                    orderScreen();
                case "X":
                    System.out.println("Thank you for visiting, See you later!");
                    return;
                default:
                    System.out.println("Invalid Option, Please try again!");
                    System.out.println("Goodbye, Have a great rest of your day!"); }

        }
    }

    private static void display() {
        System.out.println("========================================");
        System.out.println("      Welcome to Skillet & Soul");
        System.out.println("========================================");
        System.out.println("O) New Order");
        System.out.println("X) Exit"); }

    public static void homeScreen() {}

    public static void orderScreen() {}

    public static void addPlate() {}

    public static void addDrink() {}

    public static void addDessert() {}

    public static void checkout() {}

    public static void cancelOrder() {}
}
