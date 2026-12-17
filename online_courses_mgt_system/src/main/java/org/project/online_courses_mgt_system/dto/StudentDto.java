package org.project.online_courses_mgt_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDto {
    Long id;
    @NotBlank(message = "Student name is required")
    String name;
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    String email;
}
