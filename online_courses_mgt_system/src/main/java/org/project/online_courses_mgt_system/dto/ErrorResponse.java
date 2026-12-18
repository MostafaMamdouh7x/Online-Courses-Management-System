package org.project.online_courses_mgt_system.dto;

import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {
    String message;
    int status;
    LocalDateTime timestamp;
}
