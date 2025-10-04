package assignment2;

public class PremiumCustomer extends Customer {
    private double discountRate;
    private int freeMileage;

    public PremiumCustomer(String id, String name, String phone, double discountRate, int freeMileage) {
        super(id, name, phone);
        this.discountRate = discountRate;
        this.freeMileage = freeMileage;
    }

    @Override
    public double getDiscount() {
        return discountRate;
    }

    public int getFreeMileage() {
        return freeMileage;
    }
}
