public class RegistrationDemo {
    public static void main(String[] args) {
        System.out.println("=== Student Onboarding ===");
        
        StudentDao db = new InMemoryStudentDao();
        InputParser parser = new InputParser();
        DataValidator validator = new DataValidator();
        OutputWriter printer = new OutputWriter();
        
        RegistrationManager manager = new RegistrationManager(db, parser, validator, printer);
        
        manager.registerFromRawInput("name=Riya;email=riya@sst.edu;phone=9876543210;program=CSE");
        
        printer.printDbDump(db);
    }
}