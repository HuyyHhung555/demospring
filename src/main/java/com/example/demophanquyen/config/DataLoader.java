package com.example.demophanquyen.config;

import com.example.demophanquyen.entity.Role;
import com.example.demophanquyen.entity.User;
import com.example.demophanquyen.repository.RoleRepository;
import com.example.demophanquyen.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Set;

@Configuration
public class DataLoader {

    @Bean
    @Transactional
    CommandLineRunner loadData(UserRepository userRepository,
                               RoleRepository roleRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                // Lưu role trước
                Role adminRole = roleRepository.save(Role.builder().name("ADMIN").build());
                Role staffRole = roleRepository.save(Role.builder().name("STAFF").build());
                Role userRole = roleRepository.save(Role.builder().name("USER").build());

                // Tạo user có role đã được lưu
                User admin = User.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("admin123"))
                        .roles(Set.of(adminRole))
                        .build();

                User staff = User.builder()
                        .username("staff")
                        .password(passwordEncoder.encode("staff123"))
                        .roles(Set.of(staffRole))
                        .build();

                User user = User.builder()
                        .username("user")
                        .password(passwordEncoder.encode("user123"))
                        .roles(Set.of(userRole))
                        .build();

                userRepository.saveAll(List.of(admin, staff, user));
            }
        };
    }
}
