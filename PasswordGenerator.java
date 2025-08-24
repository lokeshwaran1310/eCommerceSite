import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        System.out.println("admin password: " + encoder.encode("adminpassword"));
        System.out.println("manager password: " + encoder.encode("managerpassword"));
        System.out.println("user password: " + encoder.encode("userpassword"));
    }
}