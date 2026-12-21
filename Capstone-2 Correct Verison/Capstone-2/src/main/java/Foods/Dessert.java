package Foods;

import Enums.DessertSize;
import org.example.OrderItem;

public class Dessert implements OrderItem {
    private DessertSize size;
    private String type;

    public Dessert(DessertSize size, String type) {
        this.size = size;
        this.type = type; }

    @Override
    public double getPrice() { return size.getPrice(); }
    @Override
    public String getDetails() { return String.format("%s %s - $%.2f", size, type, getPrice()); }
}
