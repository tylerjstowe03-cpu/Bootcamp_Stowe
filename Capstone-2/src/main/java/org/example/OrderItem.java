package org.example;

public interface OrderItem {
    double getPrice();
    String getDetails();

    @Override
    public double getPrice() {
        return size.getPrice() + addOns.stream().mapToDouble(emp -> emp.getPrice(size)).sum(); }
    @Override
    public String getDetails() { return size + "/n" + entree; }

}
