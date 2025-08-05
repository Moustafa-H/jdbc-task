package org.example.jdbctask.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity(name = "courseauthor")
public class CourseAuthor {
    @Id
    @ManyToOne
    @JoinColumn(name = "courseid")
    private Course course;

    @Id
    @ManyToOne
    @JoinColumn(name = "authorid")
    private Author author;

    public CourseAuthor() {}

    public CourseAuthor(Course course, Author author) {
        this.course = course;
        this.author = author;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }
}
