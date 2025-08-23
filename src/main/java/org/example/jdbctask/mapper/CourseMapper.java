package org.example.jdbctask.mapper;

import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CourseMapper {
    CourseMapper INSTANCE = Mappers.getMapper(CourseMapper.class);

//    @Mapping(target = "name", source = "id", qualifiedByName = "dsa")
    CourseDTO courseToDto(Course course);
    Course dtoToCourse(CourseDTO courseDTO);
    List<CourseDTO> coursesToDtos(List<Course> courses);

//    @Named("dsa")
//    default String asd(Integer id) {
//        return "passport";
//    }
}
