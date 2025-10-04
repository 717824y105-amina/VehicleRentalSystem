package assignment2;

public abstract class Vehicle {
    protected String id;
    protected String brand;
    protected String model;
    protected double dailyRate;
    protected boolean available;

    public Vehicle(String id, String brand, String model, double dailyRate) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.dailyRate = dailyRate;
        this.available = true;
    }

    public void rent() {
        this.available = false;
    }

    public void returnVehicle() {
        this.available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public String getModel() {
        return model;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + " - " + brand + " " + model +
               " | Rate: " + dailyRate + " | Available: " + available;
    }
}
