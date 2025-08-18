package org.example.jdbctask.controller;

import lombok.RequiredArgsConstructor;
import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.service.CourseRetriever;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class DiscoverController {
    private final CourseRetriever courseRetriever;

    @GetMapping("/discover")
    public ResponseEntity<List<CourseDTO>> discoverCourses() {
        return ResponseEntity.ok(courseRetriever.getCourses());
    }
}
