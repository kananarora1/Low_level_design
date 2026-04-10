import java.util.*;

public class CafeteriaSystem {
    private final Map<String, MenuItem> menu = new LinkedHashMap<>();
    private final FileStore store = new FileStore();
    private final InvoiceCalculator calculator;
    private final InvoicePrinter printer;
    private int invoiceSeq = 1000;

    public CafeteriaSystem() {
        this.calculator = new InvoiceCalculator(menu);
        this.printer = new InvoicePrinter(menu);
    }

    public void addToMenu(MenuItem i) { menu.put(i.id, i); }

    public void checkout(String customerType, List<OrderLine> lines) {
        String invId = "INV-" + (++invoiceSeq);

        double subtotal = calculator.calculateSubtotal(lines);
        double taxPct = TaxRules.taxPercent(customerType);
        double tax = calculator.calculateTax(customerType, subtotal);
        double discount = calculator.calculateDiscount(customerType, subtotal, lines.size());
        double total = calculator.calculateTotal(subtotal, tax, discount);

        String formatted = printer.formatInvoice(invId, lines, subtotal, taxPct, tax, discount, total);
        printer.printInvoice(formatted);

        store.save(invId, formatted);
        System.out.println("Saved invoice: " + invId + " (lines=" + store.countLines(invId) + ")");
    }
}
