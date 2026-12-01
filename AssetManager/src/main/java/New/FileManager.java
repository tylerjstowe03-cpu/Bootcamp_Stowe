package New;

import org.example.Vehicle;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileManager {

    public void saveContract(Contract contract) {

        try (PrintWriter writer = new PrintWriter(
                new FileWriter("contracts.csv", true))) {

            Vehicle vehicle = contract.getVehicle();
            String info = contract.getDate() + "|"
                    + contract.getCustomerName() + "|"
                    + contract.getCustomerEmail() + "|"
                    + contract.getVin() + "|"
                    + vehicle.getYear() + "|"
                    + vehicle.getMakeModel() + "|"
                    + vehicle.getOdometer() + "|"
                    + vehicle.getOriginalCose();

            if (contract instanceof Sales) {
                Sales sale = (Sales) contract;

                writer.printf(
                        "SALE|%s|%.2f|%.2f|%.2f|%.2f|%s|%.2f%n",
                        info,
                        sale.getSalesTax(),
                        sale.getRecordingFee(),
                        sale.getProcessingFee(),
                        sale.getTotalPrice(),
                        sale.isFinance() ? "YES" : "NO",
                        sale.getMonthlyPayment());

            } else if (contract instanceof Lease) {
                Lease lease = (Lease) contract;

                writer.printf(
                        "LEASE|%s|%.2f|%.2f|%.2f|%.2f%n",
                        info,
                        lease.getExpectedEndingValue(),
                        lease.getLeaseFee(),
                        lease.getTotalPrice(),
                        lease.getMonthlyPayment()); }

            if (writer.checkError()) {
                throw new IOException("Could not write contract."); }
            System.out.println("Contract saved!");
        } catch (IOException e) {
            throw new RuntimeException("Could not save contract.", e); }
    }
}
