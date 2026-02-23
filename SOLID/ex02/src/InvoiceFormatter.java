public class InvoiceFormatter 
{
    // Invoice ko ek readable string banane ka kaam.
    // Yahan sab details line by line format hoti hain.
    public String format(Invoice invoice) 
    {
        StringBuilder builder = new StringBuilder();
        
        builder.append("Invoice# ").append(invoice.id).append("\n");
        
        for (OrderLineWithPrice line : invoice.lines) {
            builder.append(String.format("- %s x%d = %.2f\n", 
                line.itemName, line.qty, line.lineTotal));
        }
        
        builder.append(String.format("Subtotal: %.2f\n", invoice.subtotal));
        builder.append(String.format("%s: %.2f\n", invoice.taxDescription, invoice.tax));
        builder.append(String.format("Discount: -%.2f\n", invoice.discount));
        builder.append(String.format("TOTAL: %.2f\n", invoice.total));
        
        return builder.toString();
    }
}