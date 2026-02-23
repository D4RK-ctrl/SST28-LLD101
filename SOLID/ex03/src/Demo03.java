import java.util.*;

public class Demo03 
{
    public static void main(String[] args) {
        System.out.println("=== Placement Eligibility ===");

        // rules ka order matter hota hai (jo pehle fail kare waisa reason milega)
        List<EligibilityRule> ruleList = List.of(
            new DisciplinaryRule(),
            new CgrRule(),
            new AttendanceRule(),
            new CreditsRule()
        );

        EligibilityRepository store = new FakeEligibilityStore();
        ReportPrinter printer = new ReportPrinter();

        EligibilityEngine engine = new EligibilityEngine(ruleList, store, printer);

        StudentProfile profile = new StudentProfile(
            "23BCS1001", "Ayaan", 8.10, 72, 18, LegacyFlags.NONE
        );

        engine.evaluateAndPrint(profile);
    }
}