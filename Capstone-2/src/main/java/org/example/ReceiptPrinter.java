package org.example;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReceiptPrinter {

    private String receiptRecords = "receipts";

    public boolean printReceipt(Order order) {

        // Create the filename
        String fileName = order.getOrderDate().toString()
                .substring(0, 19)
                .replace("-", "")
                .replace("T", "-")
                .replace(":", "") + ".txt";

        String receipt = "====== Welcome to Skillet & Soul ======"
                + "Order Date: " + order.getOrderDate() + "\n\n"
                + order.getDetails() + "\n"
                + "========================================"
                + "Order Total: $" + order.getTotal() + "\n"
                + "========================================"
                + "Thank you for your purchase!";
        // Save the receipt
        try {
            Files.writeString(Path.of(receiptRecords, fileName), receipt);
            System.out.println("Receipt saved successfully!");
            return true;
        } catch (IOException e) {
            System.out.println("Unable to save receipt.");
            return false; }
    }
}