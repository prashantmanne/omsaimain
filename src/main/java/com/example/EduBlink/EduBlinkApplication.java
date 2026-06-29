package com.example.EduBlink;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.EduBlink.Repository.UserRepository;
import com.example.EduBlink.entity.User;

@SpringBootApplication
public class EduBlinkApplication {

    public static void main(String[] args) {
        SpringApplication.run(EduBlinkApplication.class, args);
    }

    @Bean
    CommandLineRunner createAdmin(UserRepository repo,
                                  PasswordEncoder encoder) {

        return args -> {

            if (repo.findByEmail("admin@gmail.com").isEmpty()) {

                User admin = new User();

                admin.setName("Admin");
                admin.setEmail("admin@gmail.com");
                admin.setPhone("+919999999999");
                admin.setPassword(encoder.encode("1234"));
                admin.setRole(User.Role.ADMIN);

                repo.save(admin);

                System.out.println("=================================");
                System.out.println("ADMIN USER CREATED");
                System.out.println("Email : admin@gmail.com");
                System.out.println("Password : admin123");
                System.out.println("=================================");
            }
        };
    }
}