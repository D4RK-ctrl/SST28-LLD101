public class StudentProfile {
    public final String roll;         // roll number
    public final String name;
    public final double cgr;          // cumulative grade
    public final int attendance;      // attendance (%) 
    public final int credits;         // earned credits
    public final int flag;            // disciplinary flag (LegacyFlags)

    public StudentProfile(String roll, String name, double cgr, int attendance, int credits, int flag) {
        this.roll = roll; this.name = name; this.cgr = cgr;
        this.attendance = attendance; this.credits = credits;
        this.flag = flag;
    }
}