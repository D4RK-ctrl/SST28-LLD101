import java.util.*;

public class CafeteriaSystem 
{
    // menu ka map – id se lookup karenge
    private final Map<String, MenuItem> menuMap = new LinkedHashMap<>();
    private final TaxRules taxRules;
    private final DiscountRules discountRules;
    private final InvoiceFormatter formatter;
    private final InvoiceStore store;
    private int nextInvoiceNumber = 1000;

    public CafeteriaSystem(TaxRules taxRules, DiscountRules discountRules,
                          InvoiceFormatter formatter, InvoiceStore store) 
    {
        this.taxRules = taxRules;
        this.discountRules = discountRules;
        this.formatter = formatter;
        this.store = store;
    }

    public void addToMenu(MenuItem item)
    {
        menuMap.put(item.id, item);
    }

    // pehle `checkout` tha, ab `processOrder` – semantically thoda clear
    public void processOrder(List<OrderLine> orderLines) 
    {
        String invoiceId = "INV-" + (++nextInvoiceNumber);

        List<OrderLineWithPrice> pricedLines = new ArrayList<>();    // original class name
        double subtotal = 0.0;
        
        for (OrderLine line : orderLines) 
        {
            MenuItem item = menuMap.get(line.itemId);
            if (item != null) 
            {
                OrderLineWithPrice pl = new OrderLineWithPrice(
                    item.name, line.qty, item.price
                );

                pricedLines.add(pl);
                subtotal += pl.lineTotal;
            }
        }

        double taxAmt = taxRules.calculateTax(subtotal);
        double discountAmt = discountRules.calculateDiscount(subtotal, orderLines.size());  // interface method
        double grandTotal = subtotal + taxAmt - discountAmt;

        Invoice invoice = new Invoice(
            invoiceId, pricedLines, subtotal, taxAmt, discountAmt, grandTotal,
            taxRules.getTaxDescription()    // interface method
        );

        String formatted = formatter.format(invoice);   // Formatter uses format()

        System.out.print(formatted);
        store.save(invoice, formatted);

        if (store instanceof FileStore) {
            int lines = ((FileStore) store).countLines(invoiceId);
            System.out.println("Saved invoice: " + invoiceId + " (lines=" + lines + ")");
        }
    }
}