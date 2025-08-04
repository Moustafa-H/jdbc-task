package org.example.jdbctask;

import org.example.jdbctask.model.Course;
import org.example.jdbctask.service.CourseService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class JdbcTaskApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(JdbcTaskApplication.class, args);

//        Course course1 = context.getBean(Course.class);
//        course1.setId(1);
//        course1.setName("asd");
//        course1.setDescription("asdasd");
//        course1.setCredit(2);
//
//        CourseService courseService = context.getBean(CourseService.class);
//        courseService.addCourse(course1);
//
//        Course course2 = courseService.viewCourse(1);
//        System.out.println(course2);
//
//        course2.setName("ewrwrw");
//        course2.setDescription("ewqqrgfghgfg");
//        course2.setCredit(4);
//        courseService.updateCourse(course2);
//
//        Course course3 = courseService.viewCourse(1);
//        System.out.println(course3);

//        courseService.deleteCourse(1);
    }

}
