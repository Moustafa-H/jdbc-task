package org.example.jdbctask.entity;

import jakarta.persistence.*;

@Entity
public class Assessment {
    @Id
    @Column(
            name = "id",
            updatable = false
    )
    private Integer id;

    @Column(
            name = "content",
            nullable = false
    )
    private String content;

    @OneToOne
    @JoinColumn(
            name = "courseid",
            unique = true
    )
    private Course course;

    public Assessment() {}

    public Assessment(Integer id, String content, Course course) {
        this.id = id;
        this.content = content;
        this.course = course;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}
