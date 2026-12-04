package Foods;

import Enums.EntreeTypes;
import Enums.PlateSize;
import org.example.AddOn;
import org.example.OrderItem;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SoulFoodPlate implements OrderItem {
    private PlateSize size;
    private EntreeTypes entree;
    private List<AddOn> addOns;
    private List<String> sauces;
    private String bread;

    public SoulFoodPlate(PlateSize size, EntreeTypes entree, List<AddOn> addOns, List<String> sauces, String bread) {
        this.size = size;
        this.entree = entree;
        this.addOns = addOns;
        this.sauces = sauces;
        this.bread = bread; }

    public PlateSize getSize() {
        return size; }
    public EntreeTypes getEntree() {
        return entree; }
    public List<AddOn> getAddOns() {
        return addOns; }
    public List<String> getSauces() {
        return sauces; }
    public String getBread() {
        return bread; }
    public void setEntree(EntreeTypes entree) {
        this.entree = entree; }
    public void setSize(PlateSize size) {
        this.size = size; }
    public void setBread(String bread) {
        this.bread = bread; }

    //Add/Remove Add-Ons and Sauces
    public void addAddOn(AddOn addOn){ addOns.add(addOn); }
    public void removeAddon(String name){ addOns.removeIf(emp -> emp.getName().equalsIgnoreCase(name)); }
    public void addSauce(String sauce) { sauces.add(sauce); }
    public void removeSauce(String sauce){ sauces.removeIf(emp -> emp.equalsIgnoreCase(sauce)); }

    // Math!! Plate Price :(
    @Override
    public double getPrice() { return size.getPrice() + addOns.stream().mapToDouble(addOn -> addOn.getPrice(size)).sum(); }
    @Override
    public String getDetails() {

        String additions = addOns.stream().map(addOn -> String.format("%s x%d - $%.2f",
                        addOn.getName(),
                        addOn.getQuantity(),
                        addOn.getPrice(size))).collect(Collectors.joining("\n"));
        return
                "Plate: " + size
                + "\nEntree: " + entree.name().replace("_", " ")
                + "\nAdd-Ons:\n" + additions
                + "\nSauces: " + String.join(", ", sauces)
                + "\nBread: " + bread
                + String.format("\nPlate Total: $%.2f", getPrice()); }

    public SoulFoodPlate(PlateSize size, EntreeTypes entree) {
        this(size, entree, new ArrayList<>(), new ArrayList<>(), "None"); }
}
