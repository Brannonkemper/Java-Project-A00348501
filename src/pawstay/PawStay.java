package pawstay;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class PawStay {

    private final Kennel[] kennels;
    private final List<Booking> bookings = new ArrayList<>();

    public PawStay() {
        kennels = new Kennel[6];
        kennels[0] = new Kennel(1, RoomType.STANDARD);
        kennels[1] = new Kennel(2, RoomType.STANDARD);
        kennels[2] = new Kennel(3, RoomType.STANDARD);
        kennels[3] = new Kennel(4, RoomType.DELUXE);
        kennels[4] = new Kennel(5, RoomType.DELUXE);
        kennels[5] = new Kennel(6, RoomType.SUITE);
    }

    public Booking book(Pet pet, RoomType roomType, LocalDate checkIn, int nights) throws KennelFullException {
        if (nights < 1) {
            throw new InvalidBookingException("A stay must be at least 1 night, not " + nights);
        }
        return book(pet, roomType, checkIn, checkIn.plusDays(nights));
    }

    public Booking book(Pet pet, RoomType roomType, LocalDate checkIn, LocalDate checkOut) throws KennelFullException {
        Size size = Size.fromWeight(pet.getWeightKg());
        if (!roomType.fits(size)) {
            throw new InvalidBookingException(pet.getName() + " is " + size + " and won't fit a " + roomType.getLabel());
        }
        Kennel kennel = findFreeKennel(roomType);
        Booking booking = new Booking(pet, kennel, checkIn, checkOut);
        kennel.checkIn(pet);
        bookings.add(booking);
        return booking;
    }

    private Kennel findFreeKennel(RoomType roomType) throws KennelFullException {
        for (Kennel kennel : kennels) {
            if (kennel.getRoomType() == roomType && kennel.isFree()) {
                return kennel;
            }
        }
        throw new KennelFullException("No free " + roomType.getLabel() + " available");
    }

    public List<Booking> findBookings(Predicate<Booking> condition) {
        List<Booking> matches = new ArrayList<>();
        for (Booking booking : bookings) {
            if (condition.test(booking)) {
                matches.add(booking);
            }
        }
        return matches;
    }

    public List<Pet> findGuests(Predicate<Pet> condition) {
        return bookings.stream()
                .map(Booking::getPet)
                .filter(condition)
                .toList();
    }

    public Kennel[] getKennels() {
        return kennels.clone();
    }

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }
}
