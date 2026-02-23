import java.util.*;

public class EligibilityEngine 
{
    private final List<EligibilityRule> ruleList;
    private final EligibilityRepository store;
    private final ReportPrinter reportPrinter;

    public EligibilityEngine(List<EligibilityRule> ruleList, 
                            EligibilityRepository store,
                            ReportPrinter reportPrinter) 
    {
        this.ruleList = ruleList;
        this.store = store;
        this.reportPrinter = reportPrinter;
    }

    public void evaluateAndPrint(StudentProfile student)
    {
        EngineResult result = runRules(student);
        
        reportPrinter.display(student, result);
        
        store.store(student.roll, result.outcome);
    }

    public EngineResult runRules(StudentProfile student) 
    {
        List<String> reasons = new ArrayList<>();
        String outcome = "ELIGIBLE";

        for (EligibilityRule rule : ruleList) {
            if (!rule.isMet(student)) {
                outcome = "NOT_ELIGIBLE";
                reasons.add(rule.reason());
                break;        // first failure pe hi nikal jao
            }
        }

        return new EngineResult(outcome, reasons);
    }
}

class EngineResult 
{
    public final String outcome;
    public final List<String> reasons;

    public EngineResult(String outcome, List<String> reasons) 
    {
        this.outcome = outcome;
        this.reasons = reasons;
    }
}