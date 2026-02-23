import java.nio.charset.StandardCharsets;

public class CsvExporter extends Exporter 
{
    @Override
    protected ExportResult doExport(ExportRequest req) 
    {
        String title = csvEscape(req.title);
        String body = csvEscape(req.body);
        
        String csv = "title,body\n" + title + "," + body + "\n";
        return new ExportResult("text/csv", csv.getBytes(StandardCharsets.UTF_8));
    }

    private String csvEscape(String field) 
    {
        if (field == null || field.isEmpty()) 
        {
            return "";
        }
        
        if (field.contains(",") || field.contains("\n") || field.contains("\"")) 
        {
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
        
        return field;
    }
}