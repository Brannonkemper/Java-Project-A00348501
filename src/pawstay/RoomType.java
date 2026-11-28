package pawstay;

public enum RoomType {
    STANDARD("Standard kennel", 25.00, Size.MEDIUM),
    DELUXE("Deluxe kennel", 40.00, Size.LARGE),
    SUITE("Suite with garden run", 60.00, Size.LARGE);

    private final String label;
    private final double nightlyRate;
    private final Size maxSize;

    RoomType(String label, double nightlyRate, Size maxSize) {
        this.label = label;
        this.nightlyRate = nightlyRate;
        this.maxSize = maxSize;
    }

    public String getLabel() {
        return label;
    }

    public double getNightlyRate() {
        return nightlyRate;
    }

    public boolean fits(Size size) {
        return size.compareTo(maxSize) <= 0;
    }

    public double costFor(int nights) {
        return nightlyRate * nights;
    }
}
