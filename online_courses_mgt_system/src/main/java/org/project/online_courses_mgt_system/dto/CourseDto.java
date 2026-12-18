package org.project.online_courses_mgt_system.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDto {

    private Long id;

    @NotBlank(message = "Course title is required")
    private String title;

    @NotNull(message = "Course hours are required")
    @Min(value = 1, message = "Course hours can't be less than 1")
    @Max(value = 200, message = "Course hours can't be more than 200")
    private Integer hours;

    @NotNull(message = "Course price is required")
    @Min(value = 0, message = "Course price can't be negative")
    private Integer price;

    @NotNull(message = "Instructor id is required")
    private Long instructorId;

    private Long enrolledStudentsCount;
}