package New;

import org.example.Vehicle;

public class Lease extends Contract {

    public Lease(String date, String customerName,
                         String customerEmail, String vin,
                         Vehicle vehicle) {
        super(date, customerName, customerEmail, vin, vehicle); }

    public double getExpectedEndingValue() {
        double price = getVehicle().getOriginalCose().doubleValue();
        return price * 0.50; }

    public double getLeaseFee() {
        double price = getVehicle().getOriginalCose().doubleValue();
        return price * 0.07; }

    @Override
    public double getTotalPrice() {
        return getExpectedEndingValue() + getLeaseFee(); }

    @Override
    public double getMonthlyPayment() {
        double monthlyRate = 0.04 / 12;
        int months = 36;

        return getTotalPrice() * monthlyRate /
                (1 - Math.pow(1 + monthlyRate, -months)); }
}
