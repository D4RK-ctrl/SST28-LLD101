public interface EligibilityRule 
{
    // ek rule sach hai ya nahi, aur fail hua toh ka reason
    boolean isMet(StudentProfile student);
    String reason();
}