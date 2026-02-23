public abstract class Exporter 
{
    // caller yahi method call karega; yeh contract enforce karta hai
    public final ExportResult exportData(ExportRequest req) 
    {
        if (req == null) {
            throw new NullPointerException("ExportRequest cannot be null");
        }
        if (req.title == null) {
            throw new NullPointerException("ExportRequest.title cannot be null");
        }
        if (req.body == null) {
            throw new NullPointerException("ExportRequest.body cannot be null");
        }

        // subclass ko actual encoding ka kaam do
        return doExport(req);
    }

    protected abstract ExportResult doExport(ExportRequest req);

    // protected keyword: subclasses hi ye method dekh sakte hain,
    // bahar se koi bypass nahi kar sakta.
}