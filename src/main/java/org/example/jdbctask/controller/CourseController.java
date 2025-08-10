package org.example.jdbctask.controller;

import org.example.jdbctask.dto.AuthorDTO;
import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CourseController {
    private CourseService courseService;

    @Autowired
    public void setCourseService(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/course/{id}")
    public ResponseEntity<CourseDTO> getCourse(@PathVariable int id) {
        try {
            return ResponseEntity.ok(courseService.viewCourse(id));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/course/add")
    public ResponseEntity<CourseDTO> addCourse(@RequestParam Integer id,
                                               @RequestParam String name,
                                               @RequestParam(required = false) String desc,
                                               @RequestParam(required = false) Integer credit) {
        CourseDTO dto = new CourseDTO(
                id,
                name,
                desc != null ? desc : "",
                credit != null ? credit : 0,
                new ArrayList<AuthorDTO>());

        return ResponseEntity.ok(courseService.addCourse(dto));
    }

    @PutMapping("/course/{id}/update")
    public ResponseEntity<CourseDTO> updateCourse(@PathVariable int id,
                               @RequestParam(required = false) String name,
                               @RequestParam(required = false) String desc,
                               @RequestParam(required = false) Integer credit) {
        try {
            CourseDTO dto = courseService.viewCourse(id);
            if (name != null) dto.setName(name);
            if (desc != null) dto.setDescription(desc);
            if (credit != null) dto.setCredit(credit);

            return ResponseEntity.ok(courseService.addCourse(dto));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/course/delete")
    public ResponseEntity<String> deleteCourse(@RequestParam int id) {
        return ResponseEntity.ok(courseService.deleteCourse(id));
    }

    @GetMapping("/courses")
    public ResponseEntity<List<CourseDTO>> getRecommendedCourses() {
        List<CourseDTO> dtos = courseService.getTopRatedCourses(2);
        return ResponseEntity.ok().body(dtos);
    }

    @GetMapping("/courses/{pageNumber}")
    public ResponseEntity<String> getRecommendedCourses(@PathVariable int pageNumber) {
        int itemsPerPage = 2;
        Page<CourseDTO> dtoPage = courseService.getPaginatedCourses(pageNumber, itemsPerPage);
        List<CourseDTO> dtos = dtoPage.get().toList();
        String res = "";
        for (CourseDTO dto : dtos) {
            res += dto.toString() + "\n";
        }
        res += dtoPage.toString().split(" containing")[0];
        return ResponseEntity.ok().body(res);
    }
}
