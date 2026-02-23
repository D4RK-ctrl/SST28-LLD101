public class TableFormatter 
{
    // printer ko help karne ke liye ek chhota table banate hain
    // Simple formatting, teen column: ID, NAME, PROGRAM
    // Ye static utility hai, koi state nahi rakhta.
    public static String render3(StudentDao db) 
    {
        StringBuilder sb = new StringBuilder();
        sb.append("| ID             | NAME | PROGRAM |\n");
        for (Student r : db.all()) {
            // %-14s means left‑justify in 14 width, etc.
            sb.append(String.format("| %-14s | %-4s | %-7s |\n", r.id, r.name, r.program));
        }
        return sb.toString();
    }
}