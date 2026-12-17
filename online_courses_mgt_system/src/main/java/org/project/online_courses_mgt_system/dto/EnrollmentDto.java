package org.project.online_courses_mgt_system.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import lombok.*;
import java.util.Date;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnrollmentDto {

    private Long id;

    Date enrolled_on;

    @NotBlank(message = "Progress is required")
    @Min(value = 0,message = "Progress can't be less than 0")
    @Max(value = 100,message = "Progress can't be more than 100")
    Integer progress;
    @NotBlank(message = "Student id is required")
    private Long studentId;
    @NotBlank(message = "Course id is required")
    private Long courseId;

}
