package org.example.jdbctask.service;

import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.entity.Course;
import org.example.jdbctask.mapper.CourseMapper;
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

    public CourseDTO addCourse(CourseDTO dto) {
        Course course = courseRepo.save(CourseMapper.INSTANCE.dtoToCourse(dto));
        System.out.println(CourseMapper.INSTANCE.courseToDto(course));
        return CourseMapper.INSTANCE.courseToDto(course);
    }

    public CourseDTO viewCourse(int id) {
        Optional<Course> course = courseRepo.findById(id);
        if (course.isPresent()) {
            return CourseMapper.INSTANCE.courseToDto(course.get());
        } else {
            return new CourseDTO();
        }
    }

    public String deleteCourse(int id) {
        courseRepo.deleteById(id);
        return "deleted successfully";
    }

    public List<CourseDTO> getTopRatedCourses(int count) {
        List<Course> courses = courseRepo.findAll()
                .stream()
                .limit(count)
                .collect(Collectors.toList());

        return CourseMapper.INSTANCE.coursesToDtos(courses);
    }

    public Page<CourseDTO> getPaginatedCourses(int pageNumber, int itemsPerPage) {
        Pageable page = PageRequest.of(pageNumber, itemsPerPage);
        Page<Course> coursePage = courseRepo.findAll(page);
        return coursePage.map(CourseMapper.INSTANCE::courseToDto);
    }
}
