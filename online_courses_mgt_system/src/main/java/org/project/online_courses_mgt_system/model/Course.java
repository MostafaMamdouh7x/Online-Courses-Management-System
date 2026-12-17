package org.project.online_courses_mgt_system.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String title;
    @NotNull
    Integer hours;
    @NotNull
    Integer price;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;


}
