package laundry.service;

public class AuthService {
    public String login(String username, String password) {
        if (username.equals("admin") && password.equals("admin123")) {
            return "ADMIN";
        } else if (username.equals("client") && password.equals("client123")) {
            return "CLIENT";
        }
        return null;
    }
}
