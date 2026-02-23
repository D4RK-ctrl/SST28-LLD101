public class Demo05 
{
    public static void main(String[] args) 
    {
        System.out.println("=== Export Demo ===");

        ExportRequest req = new ExportRequest("Weekly Report", SampleData.getLongBody());
        Exporter pdfExporter = new PdfExporter();
        Exporter csvExporter = new CsvExporter();
        Exporter jsonExporter = new JsonExporter();

        System.out.println("PDF: " + safeExport(pdfExporter, req));
        System.out.println("CSV: " + safeExport(csvExporter, req));
        System.out.println("JSON: " + safeExport(jsonExporter, req));
    }

    private static String safeExport(Exporter e, ExportRequest r) 
    {
        try 
        {
            ExportResult out = e.exportData(r);
            return "OK bytes=" + out.data.length;
        } 
        catch (RuntimeException ex) 
        {
            return "ERROR: " + ex.getMessage();
        }
    }
}