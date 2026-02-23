public class FakeEligibilityStore implements EligibilityRepository 
{
    @Override
    public void store(String rollNo, String status) 
    {
        // bas console pe simulate storing
        System.out.println("Saved evaluation for roll=" + rollNo);
    }
}