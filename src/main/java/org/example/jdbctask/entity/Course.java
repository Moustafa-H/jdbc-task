package org.example.jdbctask.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Course {
    @Id
    @Column(
            updatable = false
    )
    private Integer id;

    @Column(
            nullable = false,
            length = 50
    )
    private String name;

    private String description;

    private Integer credit;


//    @ManyToMany(mappedBy = "courses")
//    private List<Author> authors;
}
