package Foods;

import Enums.PlateSize;
import Enums.EntreeTypes;

public class SignaturePlate extends SoulFoodPlate {

    private String name;
    public SignaturePlate(String name, PlateSize size, EntreeTypes entree) {
        super(size, entree);
        this.name = name; }

    public String getName() {
        return name; }

    @Override
    public String getDetails() {return "Signature Plate: " + name + "\n" + super.getDetails(); }
}
