package com.example.successcorner.config;


import com.example.successcorner.model.User;
import com.example.successcorner.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        
        System.out.println("\n========================================");
        System.out.println("  INITIALIZING DEFAULT USERS");
        System.out.println("========================================\n");

        // Test password encoder first
        String testPass = "test123";
        String encoded = passwordEncoder.encode(testPass);
        boolean matches = passwordEncoder.matches(testPass, encoded);
        
        System.out.println("Password Encoder Test:");
        System.out.println("  Plain: " + testPass);
        System.out.println("  Encoded: " + encoded);
        System.out.println("  Matches: " + matches);
        System.out.println();

        // Create Admin User
        createUser("admin", "admin123", "ROLE_ADMIN", 
                   "Administrator", "admin@successcorner.com");

        // Create Teacher User
        createUser("teacher", "teacher123", "ROLE_TEACHER", 
                   "John Teacher", "teacher@successcorner.com");

        // Create Student User
        createUser("student", "student123", "ROLE_STUDENT", 
                   "Jane Student", "student@successcorner.com");

        System.out.println("\n========================================");
        System.out.println("  INITIALIZATION COMPLETE!");
        System.out.println("========================================");
        System.out.println("\nLogin Credentials:");
        System.out.println("  Admin:   admin / admin123");
        System.out.println("  Teacher: teacher / teacher123");
        System.out.println("  Student: student / student123");
        System.out.println("========================================\n");
    }

    private void createUser(String username, String plainPassword, String role, 
                           String fullName, String email) {
        if (userRepository.findByUsername(username).isEmpty()) {
            String encodedPassword = passwordEncoder.encode(plainPassword);
            
            User user = new User();
            user.setUsername(username);
            user.setPassword(encodedPassword);
            user.setRole(role);
            user.setFullName(fullName);
            user.setEmail(email);
            
            userRepository.save(user);
            
            System.out.println("✓ Created user: " + username);
            System.out.println("  Role: " + role);
            System.out.println("  Plain password: " + plainPassword);
            System.out.println("  Encoded password: " + encodedPassword.substring(0, 30) + "...");
            System.out.println();
        } else {
            System.out.println("✓ User already exists: " + username);
            System.out.println();
        }
    }
}