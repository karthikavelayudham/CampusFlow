
package com.campusflow.campusflow.config;

import com.campusflow.campusflow.entity.Role;
import com.campusflow.campusflow.entity.User;
import com.campusflow.campusflow.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            Environment environment) {

        return args -> {

            String adminPassword =
                    environment.getRequiredProperty("ADMIN_PASSWORD");

            User admin = userRepository.findByUsername("admin")
                    .orElseGet(() -> new User(
                            "admin",
                            "admin@campusflow.com",
                            passwordEncoder.encode(adminPassword),
                            Role.ADMIN
                    ));

            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);

            System.out.println("ADMIN account created/updated successfully!");
        };
    }
}
