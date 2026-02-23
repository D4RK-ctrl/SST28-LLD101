import java.util.*;

// In-memory implementation, simple aur Hindi me comment
public class InMemoryStudentDao implements StudentDao 
{
    private final List<Student> students = new ArrayList<>();

    @Override
    public void save(Student record) 
    {
        students.add(record);
    }

    @Override
    public int count() 
    {
        return students.size();
    }

    @Override
    public List<Student> all() 
    {
        return Collections.unmodifiableList(students);
    }
}


/*
    - Agar kabhi future me SQL me shift hona hoga toh, 
    - we will just make another SQLDb class that will implement the same interface.
*/