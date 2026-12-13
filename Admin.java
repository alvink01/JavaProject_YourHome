package yourhome;

public class Admin extends Person {

    public Admin(String name, String email, String password) {
        super(name, email, password, "Head Office");
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}