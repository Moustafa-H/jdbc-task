package org.example.jdbctask;

import org.example.jdbctask.repository.CourseRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class JdbcTaskApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(JdbcTaskApplication.class, args);
    }

}
