package org.example.jdbctask.repo;

import org.example.jdbctask.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class CourseRepo {
    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void addCourse(Course course) {
        String sql = "insert into course(id, name, description, credit) values(?,?,?,?)";
        int rows = jdbcTemplate.update(sql, course.getId(), course.getName(), course.getDescription(), course.getCredit());
        System.out.println(rows + " row/s affected after addition");
    }

    public void updateCourse(Course course) {
        String sql = "update course set name=?, description=?, credit=? where id=?";
        int rows = jdbcTemplate.update(sql, course.getName(), course.getDescription(), course.getCredit(), course.getId());
        System.out.println(rows + " row/s affected after update");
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

    public void deleteCourse(int id) {
        String sql = "delete from course where id=" + id;
        int rows = jdbcTemplate.update(sql);
        System.out.println(rows + " row/s affected after deletion");
    }
}
