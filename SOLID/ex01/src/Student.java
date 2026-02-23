public class Student {
    // immutable record fields
    public final String id;
    public final String name;
    public final String email;
    public final String phone;
    public final String program;

    public Student(String id, String name, String email, String phone, String program) {
        this.id = id; this.name = name; this.email = email; this.phone = phone; this.program = program;
    }

    @Override
    public String toString() {
        // confirmation print me ye waise hi dikhaya jayega
        return "Student{id='" + id + "', name='" + name + "', email='" + email + "', phone='" + phone + "', program='" + program + "'}";
    }
}