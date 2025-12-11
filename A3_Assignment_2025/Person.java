public class Person {
    protected String fullName;
    protected int registrationNumber;
    protected String email;
    //Constructors
    public Person(String fn, int rn, String email) {
        this.fullName = fn;
        this.registrationNumber = rn;
        this.email = email;
    }
    //Getters
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public int getRegistrationNumber() { return registrationNumber; }
    protected Person(){}
}
