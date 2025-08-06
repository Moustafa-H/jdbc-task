package org.example.jdbctask.controller;

import org.example.jdbctask.entity.Course;
import org.example.jdbctask.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {
    private CourseService courseService;

    @Autowired
    public void setCourseService(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/course/{id}")
    public String getCourse(@PathVariable int id) {
        Course c = courseService.viewCourse(id);
        return c.getId() != null ? c.toString() : "Not found.";
    }

    @PostMapping("/course/add")
    public String addCourse(@RequestParam int id,
                            @RequestParam String name,
                            @RequestParam(required = false) String desc,
                            @RequestParam(required = false) Integer credit) {
        Course course = new Course(
                id,
                name,
                desc != null ? desc : "",
                credit != null ? credit : 0 );
        return courseService.addCourse(course);
    }

    @PutMapping("/course/{id}/update")
    public String updateCourse(@PathVariable int id,
                               @RequestParam(required = false) String name,
                               @RequestParam(required = false) String desc,
                               @RequestParam(required = false) Integer credit) {
        Course course = courseService.viewCourse(id);
        if (name != null) course.setName(name);
        if (desc != null) course.setDescription(desc);
        if (credit != null) course.setCredit(credit);
        return courseService.updateCourse(course);
    }

    @DeleteMapping("/course/delete")
    public String deleteCourse(@RequestParam int id) {
        return courseService.deleteCourse(id);
    }

    @GetMapping("/courses")
    public String getRecommendedCourses() {
        List<Course> courses = courseService.getTopRatedCourses(2);
        String res = "";
        for (Course c : courses) {
            res += c.toString() + "\n";
        }
        return res;
    }

    @GetMapping("/courses/{pageNumber}")
    public String getRecommendedCourses(@PathVariable int pageNumber) {
        int itemsPerPage = 2;
        Page<Course> coursePage = courseService.getPaginatedCourses(pageNumber, itemsPerPage);
        List<Course> courses = coursePage.get().toList();
        String res = "";
        for (Course c : courses) {
            res += c.toString() + "\n";
        }
        res += coursePage.toString().split(" containing")[0];
        return res;
    }
}
