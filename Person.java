package yourhome;

public abstract class Person {
    private String name;
    private String email;
    private String password;
    private String address;

    public Person(String name, String email, String password, String address) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
    }

    // Each subclass returns its own role
    public abstract String getRole();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public boolean checkPassword(String attempt) {
        return password.equals(attempt);
    }

    @Override
    public String toString() {
        return "[" + getRole() + "] " + name + " | " + email + " | " + address;
    }
}