package assignment2;

public class Bill {
    private String billId;
    private double totalAmount;
    private RentalTransaction rental;
    private ReturnTransaction returnTx;

    public Bill(String billId, RentalTransaction rental, ReturnTransaction returnTx) {
        this.billId = billId;
        this.rental = rental;
        this.returnTx = returnTx;
        this.totalAmount = rental.calculateCost() + returnTx.calculatePenalty();
    }

    public void printBill() {
        System.out.println("\nBILL");
        System.out.println("Customer: " + rental.getCustomer().getName());
        System.out.println("Vehicle: " + rental.getVehicle().getModel());
        System.out.println("Rental Cost: " + rental.calculateCost());
        System.out.println("Penalty: " + returnTx.calculatePenalty());
        System.out.println("TOTAL: " + totalAmount);
        System.out.println("\n");
    }
}
