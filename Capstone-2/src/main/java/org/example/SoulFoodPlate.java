package org.example;

import java.util.List;

public class SoulFoodPlate {
    private PlateSize size;
    private EntreeType entree;
    private List<AddOn> addOns;
    private List<String> sauces;
    private String bread;

    public SoulFoodPlate(PlateSize size, Entree entree, List<AddOn> addOns, List<String> sauces, String bread) {
        this.size = size;
        this.size = entree;
        this.addOns = addOns;
        this.sauces = sauces;
        this.bread = bread; }

    public PlateSize getSize() {
        return size; }
    public EntreeType getEntree() {
        return entree; }
    public List<AddOn> getAddOns() {
        return addOns; }
    public List<String> getSauces() {
        return sauces; }
    public String getBread() {
        return bread; }
    public void setEntree(EntreeType entree) {
        this.entree = entree; }
    public void setSize(PlateSize size) {
        this.size = size; }
    public void setBread(String bread) {
        this.bread = bread; }

    //Add/Remove Add-Ons and Sauces
    public void addAddOn(AddOn addOn){ addOns.add(addOn); }
    public void removeAddon(String name){ addOns.removeIf(emp -> emp.getName().equalsIgnoreCase(name)); }
    public void addSauce(String sauce){ sauces.removeIf(emp -> emp.equalsIgnoreCase(sauce)); }
    public void removeSauce(String sauce){ sauces.removeIf(emp -> emp.equalsIgnoreCase(sauce)); }

    

}
