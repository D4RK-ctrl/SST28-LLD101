import java.util.*;

public class RegistrationManager 
{
    private final StudentDao repository;
    private final InputParser parser;
    private final DataValidator validator;
    private final OutputWriter printer;

    public RegistrationManager(StudentDao repository, 
                             InputParser parser,
                             DataValidator validator,
                             OutputWriter printer) 
    {
        this.repository = repository;
        this.parser = parser;
        this.validator = validator;
        this.printer = printer;
    }

    public void registerFromRawInput(String raw) 
    {
        printer.printInput(raw);
        
        // Parse karenge
        RegistrationInfo info = parser.parse(raw);
        
        // Validate karenge
        List<String> errors = validator.validate(info);
        if (!errors.isEmpty()) {
            printer.printValidationErrors(errors);
            return;
        }
        
        // Generate ID ( phele se sahi tha )
        String id = IdGenerator.generateStudentId(repository.count());
        
        // Create Record
        Student record = new Student(id, info.name, info.email, info.phone, info.program);
        
        // Save ( currently in-memory )
        repository.save(record);
        
        // Printing Success
        printer.printSuccess(id, repository.count());
        printer.printStudentRecord(record);
    }
}