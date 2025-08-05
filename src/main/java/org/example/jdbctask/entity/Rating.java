package org.example.jdbctask.entity;

import jakarta.persistence.*;

@Entity
public class Rating {
    @Id
    @Column(
            name = "id",
            updatable = false
    )
    private Integer id;

    @Column(
            name = "number",
            nullable = false
    )
    private int number;

    @ManyToOne
    @JoinColumn(name = "courseid")
    private Course course;

    public Rating() {}

    public Rating(Integer id, int number, Course course) {
        this.id = id;
        this.number = number;
        this.course = course;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}
