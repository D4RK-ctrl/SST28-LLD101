public class ExportRequest {
    public final String title;   // report ka title
    public final String body;    // jis content ko export karna hai

    public ExportRequest(String title, String body) {
        this.title = title;
        this.body = body;
    }
}