import java.util.Objects;

// Abstract class: a common "blueprint" for Participant and Organizer.
// You cannot create a Person object directly, only its children.
public abstract class Person {
    private String name;
    private String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    // Every child must write its own version of this method
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + ": " + name + " <" + email + ">";
    }

    // Two people are equal if they have the same email
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person other = (Person) o;
        return email.equals(other.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}