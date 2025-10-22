package com.example.faradars;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories
public class FaradarsApplication {

    public static void main(String[] args) {
        SpringApplication.run(FaradarsApplication.class, args);
    }

}
