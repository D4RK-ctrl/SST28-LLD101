public interface InvoiceStore 
{
    // yeh persist karne ka abstraction hai
    void save(Invoice invoice, String content);
}