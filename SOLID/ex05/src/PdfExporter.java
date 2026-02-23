import java.nio.charset.StandardCharsets;

public class PdfExporter extends Exporter 
{
    @Override
    protected ExportResult doExport(ExportRequest req) 
    {
        // fake PDF content banaya — real world mein kisi lib se generate hota
        String pdfContent = "PDF(" + req.title + "):" + req.body;
        return new ExportResult("application/pdf", pdfContent.getBytes(StandardCharsets.UTF_8));
    }
}