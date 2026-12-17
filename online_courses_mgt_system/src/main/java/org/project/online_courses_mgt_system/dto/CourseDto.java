package org.project.online_courses_mgt_system.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDto {

    Long id;
    @NotBlank(message = "Course title is required")
    String title;
    @Min(value = 1,message = "Course hours can't be less than 1")
    @Max(value = 200,message = "Course hours can't be more than 200")
    Integer hours;
    @Min(value = 0,message = "Course price can't be negative ")
    Integer price;

    @NotBlank(message = "Instructor id is required")
    private Long  instructorId;

}
