package pawstay;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public final class Invoice {

    private static final int WIDTH = 64;

    private Invoice() {
    }

    public static String build(Owner owner, List<Billable> items) {
        var today = LocalDate.now();
        var format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var line = "-".repeat(WIDTH);

        var sb = new StringBuilder();
        sb.append("=".repeat(WIDTH)).append('\n');
        sb.append(center("PAWSTAY KENNELS - INVOICE")).append('\n');
        sb.append("=".repeat(WIDTH)).append('\n');
        sb.append("Customer: ").append(owner.getName().toUpperCase()).append('\n');
        sb.append("Phone:    ").append(owner.getPhone()).append('\n');
        sb.append("Date:     ").append(today.format(format)).append('\n');
        sb.append("Due by:   ").append(today.plusDays(14).format(format)).append('\n');
        sb.append(line).append('\n');

        for (var item : items) {
            sb.append(item.billLine()).append('\n');
        }

        sb.append(line).append('\n');
        sb.append("%-50s EUR %8.2f".formatted("TOTAL (incl. VAT)", Billable.total(items))).append('\n');
        sb.append("=".repeat(WIDTH));
        return sb.toString();
    }

    private static String center(String text) {
        var padding = (WIDTH - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text;
    }
}
