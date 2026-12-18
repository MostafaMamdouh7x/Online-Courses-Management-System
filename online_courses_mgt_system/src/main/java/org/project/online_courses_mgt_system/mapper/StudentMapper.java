package org.project.online_courses_mgt_system.mapper;

import org.project.online_courses_mgt_system.dto.StudentDto;
import org.project.online_courses_mgt_system.model.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public  Student toEntity(StudentDto dto) {

        return Student.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .build();
    }

    public  StudentDto toDTO(Student student) {

        return StudentDto.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .build();
    }
}
