package New;

import org.example.Vehicle;

public class Sales extends Contract {
    private boolean finance;

    public Sales(String date, String customerName,
                 String customerEmail, String vin,
                 Vehicle vehicle, boolean finance) {
        super(date, customerName, customerEmail, vin, vehicle);
        this.finance = finance; }

    public boolean isFinance() {
        return finance; }
    public double getSalesTax() {
        return getVehicle().getOriginalCose().doubleValue() * 0.05; }
    public double getRecordingFee() {
        return 100; }
    public double getProcessingFee() {
        double price = getVehicle().getOriginalCose().doubleValue();

        if (price < 10000) {
            return 295;
        } return 495; }

    @Override
    public double getTotalPrice() {
        double price = getVehicle().getOriginalCose().doubleValue();
        return price + getSalesTax()
                + getRecordingFee()
                + getProcessingFee(); }

    @Override
    public double getMonthlyPayment() {
        if (!finance) {
            return 0; }
        double price = getVehicle().getOriginalCose().doubleValue();
        double interest;
        int months;

        if (price >= 10000) {
            interest = 0.0425;
            months = 48;
        } else {
            interest = 0.0525;
            months = 24; }
        double monthlyRate = interest / 12;
        return getTotalPrice() * monthlyRate /
                (1 - Math.pow(1 + monthlyRate, -months)); }
}
