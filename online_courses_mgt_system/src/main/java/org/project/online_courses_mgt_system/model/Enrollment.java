package org.project.online_courses_mgt_system.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "enrollments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    Date enrolled_on;
    @NotNull
    Integer progress;

    @OneToOne
    @JoinColumn(name = "student_id")
    @NotNull
    private Student student;

    @OneToOne
    @JoinColumn(name = "course_id")
    @NotNull
    private Course course;

}
