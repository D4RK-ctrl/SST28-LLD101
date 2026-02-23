import java.util.*;

public class AuditLog {
    // simple in‑memory list of entries
    private final List<String> logs = new ArrayList<>();

    // caller jab bhi kuch bheje to record karne ke liye
    public void record(String entry) { logs.add(entry); }

    // kuch jagah code mein `add` use ho raha tha, alias bana diya
    public void add(String entry) { record(entry); }

    // audit mein total kitne entries hain
    public int count() { return logs.size(); }
    public int size() { return logs.size(); }     // purana naam bhi chalta rahe
}