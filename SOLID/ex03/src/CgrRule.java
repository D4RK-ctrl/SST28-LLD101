public class CgrRule implements EligibilityRule 
{
    private static final double MIN_CGR = 8.0;

    @Override
    public boolean isMet(StudentProfile student) 
    {
        return student.cgr >= MIN_CGR;
    }

    @Override
    public String reason() 
    {
        return "CGR below " + MIN_CGR;
    }
}