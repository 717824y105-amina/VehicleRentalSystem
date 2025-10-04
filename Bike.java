package assignment2;

public class Bike extends Vehicle {
    private String type;
    private boolean helmetIncluded;

    public Bike(String id, String brand, String model, double dailyRate, String type, boolean helmetIncluded) {
        super(id, brand, model, dailyRate);
        this.type = type;
        this.helmetIncluded = helmetIncluded;
    }

    public String getType() {
        return type;
    }

    public boolean isHelmetIncluded() {
        return helmetIncluded;
    }

    @Override
    public String toString() {
        return super.toString() + " | Type: " + type + " | Helmet: " + (helmetIncluded ? "Yes" : "No");
    }
}
