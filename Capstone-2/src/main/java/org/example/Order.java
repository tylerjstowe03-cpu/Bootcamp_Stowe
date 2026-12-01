package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    static List<OrderItem> items = new ArrayList<>();
   LocalDateTime currentDateTime = LocalDateTime.now();

   public void addItem(OrderItem item) {}

   public double getTotal() {
       return 0; }

    public String getDetails() {
        return ""; }

    public boolean isEmpty() {
        return false; }
}
