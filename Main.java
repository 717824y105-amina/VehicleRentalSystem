package assignment2;

import java.time.LocalDate;
import java.util.*;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static List<Vehicle> vehicles = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();
    private static List<RentalTransaction> rentals = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nVehicle Rental System");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Add Customer");
            System.out.println("3. Rent Vehicle");
            System.out.println("4. Return Vehicle");
            System.out.println("5. Display Vehicles");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addVehicle();
                case 2 -> addCustomer();
                case 3 -> rentVehicle();
                case 4 -> returnVehicle();
                case 5 -> displayVehicles();
                case 6 -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addVehicle() {
        System.out.print("Enter type (car/bike): ");
        String type = sc.next();
        System.out.print("Enter id, brand, model, rate: ");
        String id = sc.next();
        String brand = sc.next();
        String model = sc.next();
        double rate = sc.nextDouble();

        if (type.equalsIgnoreCase("car")) {
            System.out.print("Enter seats: ");
            int seats = sc.nextInt();
            System.out.print("Enter fuel type: ");
            String fuel = sc.next();
            vehicles.add(new Car(id, brand, model, rate, seats, fuel));
        } else {
            System.out.print("Enter bike type: ");
            String btype = sc.next();
            System.out.print("Helmet included? (true/false): ");
            boolean helmet = sc.nextBoolean();
            vehicles.add(new Bike(id, brand, model, rate, btype, helmet));
        }

        System.out.println("Vehicle added!");
    }

    private static void addCustomer() {
        System.out.print("Premium? (y/n): ");
        String type = sc.next();
        System.out.print("Enter id, name, phone: ");
        String id = sc.next();
        String name = sc.next();
        String phone = sc.next();

        if (type.equalsIgnoreCase("y"))
            customers.add(new PremiumCustomer(id, name, phone, 0.1, 100));
        else
            customers.add(new Customer(id, name, phone));

        System.out.println("Customer added!");
    }

    private static void rentVehicle() {
        displayVehicles();
        System.out.print("Enter vehicle id: ");
        String vid = sc.next();
        Vehicle v = vehicles.stream()
                .filter(x -> x.getId().equals(vid) && x.isAvailable())
                .findFirst().orElse(null);
        if (v == null) { System.out.println("Not available!"); return; }

        System.out.print("Enter customer id: ");
        String cid = sc.next();
        Customer c = customers.stream()
                .filter(x -> x.getId().equals(cid))
                .findFirst().orElse(null);
        if (c == null) { System.out.println("Customer not found!"); return; }

        System.out.print("Enter days: ");
        int days = sc.nextInt();
        String rid = "R" + (rentals.size() + 1);
        RentalTransaction rt = new RentalTransaction(rid, v, c, days);
        rentals.add(rt);
        System.out.println("Vehicle rented successfully with Rental ID: " + rid);
    }

    private static void returnVehicle() {
        System.out.print("Enter rental id: ");
        String rid = sc.next();
        RentalTransaction rt = rentals.stream()
                .filter(r -> r.getRentalId().equals(rid))
                .findFirst().orElse(null);

        if (rt == null) { System.out.println("Invalid rental id!"); return; }

        ReturnTransaction ret = new ReturnTransaction("RET" + rid, rt, LocalDate.now());
        Bill bill = new Bill("B" + rid, rt, ret);
        bill.printBill();
    }

    private static void displayVehicles() {
        vehicles.forEach(System.out::println);
    }
}
