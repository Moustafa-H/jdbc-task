package org.example.jdbctask.service;

import org.example.jdbctask.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String addCourse(Course course) {
        String sql = "insert into course(id, name, description, credit) values(?,?,?,?)";
        int rows = jdbcTemplate.update(sql, course.getId(), course.getName(), course.getDescription(), course.getCredit());
        return rows + " row/s affected after addition";
    }

    public String updateCourse(Course course) {
        String sql = "update course set name=?, description=?, credit=? where id=?";
        int rows = jdbcTemplate.update(sql, course.getName(), course.getDescription(), course.getCredit(), course.getId());
        return rows + " row/s affected after update";
    }

    public Course viewCourse(int id) {
        String sql = "select * from course where id=" + id;

        RowMapper<Course> mapper = (rs, row) -> {
            Course course = new Course();
            course.setId(rs.getInt(1));
            course.setName(rs.getString(2));
            course.setDescription(rs.getString(3));
            course.setCredit(rs.getInt(4));
            return course;
        };

        return jdbcTemplate.query(sql, mapper).getFirst();
    }

    public String deleteCourse(int id) {
        String sql = "delete from course where id=" + id;
        int rows = jdbcTemplate.update(sql);
        return rows + " row/s affected after deletion";
    }

    public List<Course> getTopRatedCourses(int count) {
        String sql = "select c.*, avg(r.number) " +
                "from course c, rating r " +
                "where c.id = r.courseId " +
                "group by c.id " +
                "order by avg(r.number) desc " +
                "limit " + count;

        RowMapper<Course> mapper = (rs, row) -> {
            Course course = new Course();
            course.setId(rs.getInt(1));
            course.setName(rs.getString(2));
            course.setDescription(rs.getString(3));
            course.setCredit(rs.getInt(4));
            return course;
        };

        return jdbcTemplate.query(sql, mapper);
    }
}
