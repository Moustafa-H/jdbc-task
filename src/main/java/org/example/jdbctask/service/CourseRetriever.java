package org.example.jdbctask.service;

import org.example.jdbctask.dto.CourseDTO;

import java.util.List;

public interface CourseRetriever {
    List<CourseDTO> getCourses();
}
