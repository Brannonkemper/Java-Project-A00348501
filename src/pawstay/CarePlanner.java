package pawstay;

public final class CarePlanner {

    private CarePlanner() {
    }

    // No default branch needed: Pet is sealed, so the compiler knows these cases cover every pet
    public static String dailyPlan(Pet pet) {
        return switch (pet) {
            case Dog d when Size.fromWeight(d.getWeightKg()) == Size.LARGE ->
                    "Large dog: " + d.getWalksPerDay() + " long walks in the field, large food bowl";
            case Dog d ->
                    "Dog: " + d.getWalksPerDay() + " short walks, small food bowl";
            case Cat c when c.isIndoorOnly() ->
                    "Indoor cat: play session twice a day, keep doors closed";
            case Cat c ->
                    "Outdoor cat: one hour in the garden run";
            case Bird b when b.canTalk() ->
                    "Talking bird: chat for 10 minutes each morning, cover cage at 9pm";
            case Bird b ->
                    "Bird: fresh seed, cover cage at 9pm";
        };
    }

    public static String roomExtras(RoomType roomType) {
        return switch (roomType) {
            case STANDARD -> "Bed and water bowl";
            case DELUXE -> "Heated bed, toys and a webcam";
            case SUITE -> {
                String extras = roomExtras(RoomType.DELUXE);
                yield extras + ", private garden run and a daily photo for the owner";
            }
        };
    }
}
