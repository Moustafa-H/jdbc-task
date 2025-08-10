package org.example.jdbctask.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rating {
    @Id
    @Column(
            updatable = false
    )
    private Integer id;

    @Column(
            nullable = false
    )
    private int number;

    @ManyToOne
    @JoinColumn(name = "courseid")
    private Course course;
}
