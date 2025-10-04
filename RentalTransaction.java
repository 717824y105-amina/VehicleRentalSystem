package assignment2;

import java.time.LocalDate;

public class RentalTransaction {
    private String rentalId;
    private Vehicle vehicle;
    private Customer customer;
    private int days;
    private LocalDate startDate;

    public RentalTransaction(String rentalId, Vehicle vehicle, Customer customer, int days) {
        this.rentalId = rentalId;
        this.vehicle = vehicle;
        this.customer = customer;
        this.days = days;
        this.startDate = LocalDate.now();
        vehicle.rent();
    }

    public double calculateCost() {
        double cost = vehicle.getDailyRate() * days;
        return cost - (cost * customer.getDiscount());
    }

    public String getRentalId() {
        return rentalId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }

    public LocalDate getStartDate() {
        return startDate;
    }
}
