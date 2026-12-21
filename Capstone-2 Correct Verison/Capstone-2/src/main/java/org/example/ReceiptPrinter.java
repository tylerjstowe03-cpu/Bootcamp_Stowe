package org.example;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptPrinter {

    private String receiptRecords = "receipts";
    public boolean printReceipt(Order order) {

        // Time!!
        LocalDateTime orderDate = order.getOrderDate();
        String date = orderDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String time = orderDate.format(DateTimeFormatter.ofPattern("HHmmss"));

        // Create the filename
        String fileName = date + "-" + time + ".txt";

        String receipt = "====== Welcome to Skillet & Soul ======\n"
                + "Order Date: " + order.getOrderDate() + "\n\n"
                + order.getDetails() + "\n"
                + "========================================\n"
                + String.format("Order Total: $%.2f%n", order.getTotal())
                + "========================================\n"
                + "Thank you for your purchase!";

        // Save the receipt
        try {
            Files.createDirectories(Path.of(receiptRecords));
            Files.writeString(Path.of(receiptRecords, fileName), receipt);
            System.out.println("Receipt saved successfully!");
            return true;
        } catch (IOException e) {
            System.out.println("Unable to save receipt.");
            return false; }
    }
}