package assignment2;

public class Car extends Vehicle {
    private int numSeats;
    private String fuelType;

    public Car(String id, String brand, String model, double dailyRate, int numSeats, String fuelType) {
        super(id, brand, model, dailyRate);
        this.numSeats = numSeats;
        this.fuelType = fuelType;
    }

    public int getNumSeats() {
        return numSeats;
    }

    public String getFuelType() {
        return fuelType;
    }

    @Override
    public String toString() {
        return super.toString() + " | Seats: " + numSeats + " | Fuel: " + fuelType;
    }
}
