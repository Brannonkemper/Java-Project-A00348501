package pawstay;

public class Kennel {

    private final int number;
    private final RoomType roomType;
    private Pet occupant;

    public Kennel(int number, RoomType roomType) {
        this.number = number;
        this.roomType = roomType;
    }

    public int getNumber() {
        return number;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public Pet getOccupant() {
        return occupant;
    }

    public boolean isFree() {
        return occupant == null;
    }

    public void checkIn(Pet pet) {
        if (!isFree()) {
            throw new IllegalStateException("Kennel " + number + " is already occupied by " + occupant.getName());
        }
        this.occupant = pet;
    }

    public void checkOut() {
        this.occupant = null;
    }

    @Override
    public String toString() {
        return "Kennel " + number + " [" + roomType.getLabel() + "] "
                + (isFree() ? "free" : "occupied by " + occupant.getName());
    }
}
