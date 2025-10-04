package assignment2;

import java.time.LocalDate;

public class ReturnTransaction {
    private String returnId;
    private RentalTransaction rental;
    private LocalDate actualReturnDate;

    public ReturnTransaction(String returnId, RentalTransaction rental, LocalDate actualReturnDate) {
        this.returnId = returnId;
        this.rental = rental;
        this.actualReturnDate = actualReturnDate;
        rental.getVehicle().returnVehicle();
    }

    public double calculatePenalty() {
        long daysLate = actualReturnDate.toEpochDay() -
                        (rental.getStartDate().plusDays(rental.getDays())).toEpochDay();
        return daysLate > 0 ? daysLate * 50.0 : 0.0;
    }

    public RentalTransaction getRental() {
        return rental;
    }
}
