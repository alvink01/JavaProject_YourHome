package yourhome;

public class User extends Person {

    public User(String name, String email, String password, String address) {
        super(name, email, password, address);
    }

    @Override
    public String getRole() {
        return "User";
    }
}