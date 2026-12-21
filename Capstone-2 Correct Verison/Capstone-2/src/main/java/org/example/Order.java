package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Order {
    private List<OrderItem> items;
    private LocalDateTime currentDateTime;

    public Order() {
        this.items = new ArrayList<>();
        this.currentDateTime = LocalDateTime.now(); }

    public List<OrderItem> getItems() {
        return List.copyOf(items); }
    public LocalDateTime getOrderDate() {
        return currentDateTime; }

    // MATH!! Order Amount
    public double getTotal() { return items.stream().mapToDouble(OrderItem::getPrice).sum(); }
    public String getDetails() { return items.stream().map(OrderItem::getDetails).collect(Collectors.joining("\n\n")); }


    public boolean isEmpty() {
        return items.isEmpty(); }
    public int getItemCount() {
        return items.size(); }
    

    // Add Item
    public void addItem(OrderItem item) {
        items.add(item); }
    public void removeItem(int index) {
        items.remove(index); }
}