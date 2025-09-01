package com.ticketing.config;

import com.ticketing.entity.Role;
import com.ticketing.entity.User;
import com.ticketing.repository.UserRepository;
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
        // Create default users if they don't exist
        createDefaultUsers();
    }
    
    private void createDefaultUsers() {
        // Create Admin user
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@system.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            admin.setFirstName("System");
            admin.setLastName("Administrator");
            admin.setActive(true);
            userRepository.save(admin);
            System.out.println("Default admin user created: admin@system.com / admin123");
        }
        
        // Create Support Agent user
        if (!userRepository.existsByUsername("agent")) {
            User agent = new User();
            agent.setUsername("agent");
            agent.setEmail("agent@system.com");
            agent.setPassword(passwordEncoder.encode("agent123"));
            agent.setRole(Role.SUPPORT_AGENT);
            agent.setFirstName("Support");
            agent.setLastName("Agent");
            agent.setActive(true);
            userRepository.save(agent);
            System.out.println("Default support agent user created: agent@system.com / agent123");
        }
        
        // Create regular User
        if (!userRepository.existsByUsername("user")) {
            User user = new User();
            user.setUsername("user");
            user.setEmail("user@system.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole(Role.USER);
            user.setFirstName("Regular");
            user.setLastName("User");
            user.setActive(true);
            userRepository.save(user);
            System.out.println("Default user created: user@system.com / user123");
        }
    }
} 