public class DisciplinaryRule implements EligibilityRule 
{
    @Override
    public boolean isMet(StudentProfile student) 
    {
        return student.flag == LegacyFlags.NONE;
    }

    @Override
    public String reason() 
    {
        return "disciplinary flag present";
    }
}