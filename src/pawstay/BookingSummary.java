package pawstay;

import java.time.LocalDate;

public record BookingSummary(String petName, LocalDate checkIn, LocalDate checkOut,
                             RoomType roomType, double cost) {

    public BookingSummary {
        if (checkOut.isBefore(checkIn)) {
            throw new IllegalArgumentException("Check-out cannot be before check-in");
        }
    }

    public static BookingSummary from(Booking booking) {
        return new BookingSummary(booking.getPet().getName(), booking.getCheckIn(),
                booking.getCheckOut(), booking.getKennel().getRoomType(), booking.cost());
    }

    public boolean isLongStay() {
        return checkIn.plusWeeks(1).isBefore(checkOut);
    }
}
