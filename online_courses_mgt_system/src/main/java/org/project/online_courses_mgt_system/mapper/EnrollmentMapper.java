package org.project.online_courses_mgt_system.mapper;

import org.project.online_courses_mgt_system.dto.EnrollmentDto;
import org.project.online_courses_mgt_system.model.Course;
import org.project.online_courses_mgt_system.model.Enrollment;
import org.project.online_courses_mgt_system.model.Student;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentMapper {
    public  Enrollment toEntity(
            EnrollmentDto dto,
            Student student,
            Course course) {

        return Enrollment.builder()
                .enrolled_on(dto.getEnrolled_on())
                .progress(dto.getProgress())
                .student(student)
                .course(course)
                .build();
    }

    public  EnrollmentDto toDTO(Enrollment enrollment) {

        return EnrollmentDto.builder()
                .id(enrollment.getId())
                .enrolled_on(enrollment.getEnrolled_on())
                .progress(enrollment.getProgress())
                .studentId(enrollment.getStudent().getId())
                .courseId(enrollment.getCourse().getId())
                .build();
    }
}
