package New;

import org.example.Vehicle;

public abstract class Contract {
    private String date;
    private String customerName;
    private String customerEmail;
    private String vin;
    private Vehicle vehicle;

    public Contract(String date, String customerName,
                    String customerEmail, String vin,
                    Vehicle vehicle) {
        this.date = date;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.vin = vin;
        this.vehicle = vehicle; }

    public String getDate() {
        return date; }
    public void setDate(String date) {
        this.date = date; }
    public String getCustomerName() {
        return customerName; }
    public void setCustomerName(String customerName) {
        this.customerName = customerName; }
    public String getCustomerEmail() {
        return customerEmail; }
    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail; }
    public String getVin() {
        return vin; }
    public void setVin(String vin) {
        this.vin = vin; }
    public Vehicle getVehicle() {
        return vehicle; }
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle; }
    public abstract double getTotalPrice();
    public abstract double getMonthlyPayment(); }
