public class Participant extends Person {
    private int age;

    public Participant(String name, String email, int age) {
        super(name, email);   // call the constructor of Person
        this.age = age;
    }

    public int getAge() { return age; }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.age = age;
    }

    @Override
    public String getRole() {
        return "Participant";
    }

    @Override
    public String toString() {
        return super.toString() + ", " + age + " y.o.";
    }
}