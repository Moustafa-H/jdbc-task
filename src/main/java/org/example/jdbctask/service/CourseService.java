package org.example.jdbctask.service;

import org.example.jdbctask.entity.Course;
import org.example.jdbctask.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private CourseRepository courseRepo;

    @Autowired
    public void setCourseRepo(CourseRepository courseRepo) {
        this.courseRepo = courseRepo;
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

    public List<Course> getTopRatedCourses(int count) {
        List<Course> courses = courseRepo.findAll();
        return courses.stream().limit(count).collect(Collectors.toList());
    }

    public Page<Course> getPaginatedCourses(int pageNumber, int itemsPerPage) {
        Pageable page = PageRequest.of(pageNumber, itemsPerPage);
        Page<Course> coursePage = courseRepo.findAll(page);
        return coursePage;
    }
}
