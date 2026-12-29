
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class UserService {

    private List<User> users = new ArrayList<>();
    // BUG-106: Temporary password reset codes
private Map<String, String> resetCodes = new HashMap<>();
private Random random = new Random();

    public UserService() {

        users.add(new User(
            "admin",
            "Admin@123",
            "admin@example.com",
            "Administrator",
            "9876543210",
            "Hyderabad"
        ));
    }

    // BUG-105: User Registration
    public String registerUser(
            String username,
            String password,
            String email,
            String fullName,
            String phone,
            String address) {

        if (username == null || username.isBlank()
        || password == null || password.length() < 8
        || email == null || !email.contains("@")
        || fullName == null || fullName.isBlank()
        || phone == null || !phone.matches("\\d{10}")
        || address == null || address.isBlank()) {

            return "Invalid registration details.";
        }

        if (findUser(username) != null) {
            return "Username already exists.";
        }

        users.add(new User(
            username, password, email,
            fullName, phone, address
        ));

        return "Registration successful!";
    }

    // BUG-101: Login Validation
    public User login(String username, String password) {

        if (username == null || password == null) {
            return null;
        }

        User user = findUser(username);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }

    // BUG-106: Password Reset
    
// BUG-106: Generate password reset OTP
public String generateResetCode(String username, String email) {

    User user = findUser(username);

    if (user == null || !user.getEmail().equalsIgnoreCase(email)) {
        return "User details do not match.";
    }

    String otp = String.format("%06d", random.nextInt(1000000));

    resetCodes.put(username.toLowerCase(), otp);

    // Simulation: In a real application, send this OTP by email.
    return "SIMULATED EMAIL SENT SUCCESSFULLY!\n"
        + "To: " + email + "\n"
        + "Subject: Password Reset OTP\n"
        + "Your OTP is: " + otp;
}

// BUG-106: Verify OTP and reset password
public String resetPassword(
        String username,
        String otp,
        String newPassword) {

    if (username == null || otp == null || newPassword == null) {
        return "Invalid password reset details.";
    }

    String savedOtp = resetCodes.get(username.toLowerCase());

    if (savedOtp == null || !savedOtp.equals(otp)) {
        return "Invalid or expired OTP.";
    }

    if (newPassword.length() < 8) {
        return "Password must contain at least 8 characters.";
    }

    User user = findUser(username);

    if (user == null) {
        return "User not found.";
    }

    user.setPassword(newPassword);
    resetCodes.remove(username.toLowerCase());

    return "Password reset successful!";
}


    // BUG-108: Profile Update
    public String updateProfile(
        String username,
        String fullName,
        String phone,
        String address) {

    try {
        User user = findUser(username);

        if (user == null) {
            return "User not found.";
        }

        if (fullName == null || fullName.isBlank()
                || phone == null || !phone.matches("\\d{10}")
                || address == null || address.isBlank()) {

            return "Invalid profile details.";
        }

        user.setFullName(fullName);
        user.setPhone(phone);
        user.setAddress(address);

        return "Profile updated successfully!";

    } catch (RuntimeException e) {
        System.err.println("Profile update error: " + e.getMessage());
        return "Profile update failed. Please try again.";
    }
}
    public User findUser(String username) {

        if (username == null) {
            return null;
        }

        for (User user : users) {

            if (user.getUsername().equalsIgnoreCase(username)) {
                return user;
            }
        }

        return null;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
}
