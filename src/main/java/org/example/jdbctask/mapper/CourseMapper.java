package org.example.jdbctask.mapper;

import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(uses = { AuthorMapper.class })
public interface CourseMapper {
    CourseMapper INSTANCE = Mappers.getMapper(CourseMapper.class);

    CourseDTO courseToDto(Course course);
    Course dtoToCourse(CourseDTO courseDTO);
    List<CourseDTO> coursesToDtos(List<Course> courses);
}
