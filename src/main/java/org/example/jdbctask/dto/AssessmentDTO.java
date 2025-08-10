package org.example.jdbctask.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssessmentDTO {
    private Integer id;
    private String content;
    private CourseDTO course;
}
