public class CreditsRule implements EligibilityRule 
{
    private static final int MIN_CREDITS = 20;

    @Override
    public boolean isMet(StudentProfile student) 
    {
        return student.credits >= MIN_CREDITS;
    }

    @Override
    public String reason() {
        return "credits below " + MIN_CREDITS;
    }
}