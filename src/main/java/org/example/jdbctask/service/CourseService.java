package org.example.jdbctask.service;

import org.example.jdbctask.entity.Course;
import org.example.jdbctask.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private CourseRepository courseRepo;

    @Autowired
    public void setCourseRepo(CourseRepository cr) {
        this.courseRepo = cr;
    }

    public String addCourse(Course course) {
        return courseRepo.save(course).toString();
    }

    public String updateCourse(Course course) {
        return courseRepo.save(course).toString();
    }

    public Course viewCourse(int id) {
        Optional<Course> c = courseRepo.findById(id);
        return c.isPresent() ? c.get() : new Course();
    }

    public String deleteCourse(int id) {
        courseRepo.deleteById(id);
        return "success";
    }

//    public List<Course> getTopRatedCourses(int count) {
//        return courseRepo.findTopByOrderBy;
//    }
}
