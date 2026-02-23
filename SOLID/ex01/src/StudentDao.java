import java.util.*;

public interface StudentDao
{
    // Data access abstraction – SRP ke liye
    // OnboardingService (ab RegistrationManager) ko pata nahi chalega kaunsa DB use ho raha.
    void save(Student record);
    int count();
    List<Student> all();
}

/*
    - Kyu ? 
    - Cuz Decouples OnboardingService from concrete FakeDb 
    - It removes hard-coded dependency.
*/