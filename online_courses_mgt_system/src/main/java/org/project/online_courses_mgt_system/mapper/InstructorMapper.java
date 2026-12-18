package org.project.online_courses_mgt_system.mapper;

import org.project.online_courses_mgt_system.dto.InstructorDto;
import org.project.online_courses_mgt_system.model.Instructor;
import org.springframework.stereotype.Component;

@Component
public class InstructorMapper {
    public  Instructor toEntity(InstructorDto dto) {

        return Instructor.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .build();
    }

    public  InstructorDto toDTO(Instructor instructor) {

        return InstructorDto.builder()
                .id(instructor.getId())
                .name(instructor.getName())
                .email(instructor.getEmail())
                .build();
    }
}
