package pawstay;

import java.util.List;

public sealed interface Billable permits Booking, ExtraService {

    double VAT_RATE = 0.23;

    double basePrice();

    String billingDescription();

    default double priceWithVat() {
        return roundToCent(basePrice() * (1 + VAT_RATE));
    }

    default String billLine() {
        return formatLine(billingDescription(), priceWithVat());
    }

    private String formatLine(String description, double amount) {
        return String.format("%-50s EUR %8.2f", description, amount);
    }

    private static double roundToCent(double amount) {
        return Math.round(amount * 100) / 100.0;
    }

    static double total(List<? extends Billable> items) {
        double total = 0;
        for (Billable item : items) {
            total += item.priceWithVat();
        }
        return roundToCent(total);
    }
}
