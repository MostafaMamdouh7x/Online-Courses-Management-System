
package org.project.online_courses_mgt_system.mapper;

import org.project.online_courses_mgt_system.dto.CourseDto;
import org.project.online_courses_mgt_system.model.Course;
import org.project.online_courses_mgt_system.model.Instructor;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public Course toEntity(CourseDto dto, Instructor instructor) {

        return Course.builder()
                .title(dto.getTitle())
                .hours(dto.getHours())
                .price(dto.getPrice())
                .instructor(instructor)
                .build();
    }

    public CourseDto toDTO(Course course, Long enrolledStudentsCount) {

        return CourseDto.builder()
                .id(course.getId())
                .title(course.getTitle())
                .hours(course.getHours())
                .price(course.getPrice())
                .instructorId(course.getInstructor().getId())
                .enrolledStudentsCount(enrolledStudentsCount)
                .build();
    }
}
