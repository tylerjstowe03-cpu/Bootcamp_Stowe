package Enums;

public enum DessertSize {
    SMALL(3.50),
    MEDIUM(5.00),
    LARGE(7.00);

    private double price;

    DessertSize(double price) {
        this.price = price; }
    public double getPrice() {
        return price; }
}
