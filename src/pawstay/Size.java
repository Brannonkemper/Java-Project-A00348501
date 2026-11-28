package pawstay;

public enum Size {
    SMALL,
    MEDIUM,
    LARGE;

    public static Size fromWeight(double weightKg) {
        if (weightKg < 10) {
            return SMALL;
        } else if (weightKg < 25) {
            return MEDIUM;
        }
        return LARGE;
    }
}
