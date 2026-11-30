package pawstay;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public final class Booking implements Billable {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("EEE dd MMM yyyy");

    private final Pet pet;
    private final Kennel kennel;
    private final LocalDate checkIn;
    private final LocalDate checkOut;

    public Booking(Pet pet, Kennel kennel, LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null) {
            throw new InvalidBookingException("Check-in and check-out dates are required");
        }
        if (checkIn.isBefore(LocalDate.now())) {
            throw new InvalidBookingException("Check-in date " + checkIn + " is in the past");
        }
        if (!checkOut.isAfter(checkIn)) {
            throw new InvalidBookingException("Check-out " + checkOut + " must be after check-in " + checkIn);
        }
        this.pet = pet;
        this.kennel = kennel;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public Pet getPet() {
        return pet;
    }

    public Kennel getKennel() {
        return kennel;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public long nights() {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }

    public double cost() {
        return kennel.getRoomType().costFor((int) nights());
    }

    @Override
    public double basePrice() {
        return cost();
    }

    @Override
    public String billingDescription() {
        return pet.getName() + ": " + nights() + " nights, " + kennel.getRoomType().getLabel();
    }

    public BookingSummary summary() {
        return BookingSummary.from(this);
    }

    @Override
    public String toString() {
        return pet.getName() + " in kennel " + kennel.getNumber()
                + " from " + checkIn.format(FORMAT) + " to " + checkOut.format(FORMAT)
                + " (" + nights() + " nights, EUR " + String.format("%.2f", cost()) + ")";
    }
}
