package com.school.attendance.config;

import com.school.attendance.model.Role;
import com.school.attendance.model.User;
import com.school.attendance.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor injection
    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create admin user if not exists
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@school.com");
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);
            System.out.println("Admin user created successfully");
        }

        // Create sample teacher
        if (userRepository.findByUsername("teacher1").isEmpty()) {
            User teacher = new User();
            teacher.setUsername("teacher1");
            teacher.setPassword(passwordEncoder.encode("teacher123"));
            teacher.setEmail("teacher@school.com");
            teacher.setRole(Role.TEACHER);
            userRepository.save(teacher);
            System.out.println("Teacher user created successfully");
        }

        // Create sample parent
        if (userRepository.findByUsername("parent1").isEmpty()) {
            User parent = new User();
            parent.setUsername("parent1");
            parent.setPassword(passwordEncoder.encode("parent123"));
            parent.setEmail("parent@example.com");
            parent.setRole(Role.PARENT);
            userRepository.save(parent);
            System.out.println("Parent user created successfully");
        }
    }
}