public class ReportPrinter {
    // sirf printing ka kaam, evaluation me kuch nahi karta
    public void display(StudentProfile s, EngineResult r) {
        System.out.println("Student: " + s.name + " (CGR=" + String.format("%.2f", s.cgr)
                + ", attendance=" + s.attendance + ", credits=" + s.credits
                + ", flag=" + LegacyFlags.nameOf(s.flag) + ")");
        System.out.println("RESULT: " + r.outcome);
        for (String reason : r.reasons) System.out.println("- " + reason);
        if (r.reasons.isEmpty() && "ELIGIBLE".equals(r.outcome)) {
            // puraana behaviour maintain rakhne ke liye koi extra print nahi
        }
    }
}