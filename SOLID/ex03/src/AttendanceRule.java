public class AttendanceRule implements EligibilityRule
{
    private static final int MIN_ATTENDANCE = 75;

    @Override
    public boolean isMet(StudentProfile student) 
    {
        return student.attendance >= MIN_ATTENDANCE;
    }

    @Override
    public String reason() 
    {
        return "attendance below " + MIN_ATTENDANCE;
    }
}