public class ExportResult {
    public final String contentType; // mime‑type
    public final byte[] data;        // actual bytes

    public ExportResult(String contentType, byte[] data) {
        this.contentType = contentType;
        this.data = data;
    }
}