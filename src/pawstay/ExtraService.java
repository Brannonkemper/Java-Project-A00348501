package pawstay;

public record ExtraService(String name, double price) implements Billable {

    public ExtraService {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Service name cannot be blank");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
    }

    public static ExtraService grooming() {
        return new ExtraService("Full groom", 35.00);
    }

    public static ExtraService vetCheck() {
        return new ExtraService("Vet health check", 50.00);
    }

    @Override
    public double basePrice() {
        return price;
    }

    @Override
    public String billingDescription() {
        return name;
    }
}
