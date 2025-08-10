package org.example.jdbctask.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Data
public class Author {
    @Id
    @Column(
            updatable = false
    )
    private Integer id;

    @Column(
            nullable = false
    )
    private String name;

    private String email;

    private Date birthdate;

//    @ManyToMany
//    @JoinTable(
//            name = "courseauthor",
//            joinColumns = @JoinColumn(name = "authorid"),
//            inverseJoinColumns = @JoinColumn(name = "courseid")
//    )
//    private List<Course> courses;
}
