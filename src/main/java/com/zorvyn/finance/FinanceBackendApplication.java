package com.zorvyn.finance;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.zorvyn.finance.entity.*;
import com.zorvyn.finance.repository.UserRepository;

@SpringBootApplication
public class FinanceBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinanceBackendApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UserRepository repo) {
        return args -> {

            if(repo.count() == 0) {

                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword("{noop}1234");
                admin.setRole(Role.ROLE_ADMIN);

                User analyst = new User();
                analyst.setUsername("analyst");
                analyst.setPassword("{noop}1234");
                analyst.setRole(Role.ROLE_ANALYST);

                User viewer = new User();
                viewer.setUsername("viewer");
                viewer.setPassword("{noop}1234");
                viewer.setRole(Role.ROLE_VIEWER);

                repo.save(admin);
                repo.save(analyst);
                repo.save(viewer);
            }
        };
    }
}