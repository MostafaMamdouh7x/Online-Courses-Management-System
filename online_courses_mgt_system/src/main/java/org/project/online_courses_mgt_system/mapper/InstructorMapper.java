package org.project.online_courses_mgt_system.mapper;

import org.project.online_courses_mgt_system.dto.InstructorDto;
import org.project.online_courses_mgt_system.model.Instructor;

public class InstructorMapper {
    public static Instructor toEntity(InstructorDto dto) {

        return Instructor.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .build();
    }

    public static InstructorDto toDTO(Instructor instructor) {

        return InstructorDto.builder()
                .id(instructor.getId())
                .name(instructor.getName())
                .email(instructor.getEmail())
                .build();
    }
}
