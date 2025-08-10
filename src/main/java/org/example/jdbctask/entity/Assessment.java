package org.example.jdbctask.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Assessment {
    @Id
    @Column(
            updatable = false
    )
    private Integer id;

    @Column(
            nullable = false
    )
    private String content;

    @OneToOne
    @JoinColumn(
            name = "courseid",
            unique = true
    )
    private Course course;
}
