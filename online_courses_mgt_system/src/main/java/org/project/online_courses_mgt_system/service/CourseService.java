
package org.project.online_courses_mgt_system.service;

import lombok.RequiredArgsConstructor;
import org.project.online_courses_mgt_system.dto.CourseDto;
import org.project.online_courses_mgt_system.mapper.CourseMapper;
import org.project.online_courses_mgt_system.model.Course;
import org.project.online_courses_mgt_system.model.Instructor;
import org.project.online_courses_mgt_system.repository.CourseRepository;
import org.project.online_courses_mgt_system.repository.InstructorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    private final CourseMapper courseMapper;

    public CourseDto createCourse(CourseDto courseDto) {

        Instructor instructor = instructorRepository
                .findById(courseDto.getInstructorId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Instructor not found"
                        )
                );

        long coursesCount = courseRepository
                .countByInstructor_Id(instructor.getId());

        if (coursesCount >= 5) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Instructor cannot have more than 5 courses"
            );
        }

        Course course = courseMapper.toEntity(courseDto, instructor);

        Course savedCourse = courseRepository.save(course);

        return courseMapper.toDTO(savedCourse, 0L);
    }

    public List<CourseDto> getAllCourses() {

        return courseRepository.findAll()
                .stream()
                .map(course -> courseMapper.toDTO(course, 0L))
                .toList();
    }

    public CourseDto getCourseById(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Course not found"
                        )
                );

        return courseMapper.toDTO(course, 0L);
    }

    public CourseDto updateCourse(Long id, CourseDto courseDto) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Course not found"
                        )
                );

        Instructor instructor = instructorRepository
                .findById(courseDto.getInstructorId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Instructor not found"
                        )
                );

        if (!course.getInstructor().getId().equals(instructor.getId())) {

            long coursesCount = courseRepository
                    .countByInstructor_Id(instructor.getId());

            if (coursesCount >= 5) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Instructor cannot have more than 5 courses"
                );
            }
        }

        course.setTitle(courseDto.getTitle());
        course.setHours(courseDto.getHours());
        course.setPrice(courseDto.getPrice());
        course.setInstructor(instructor);

        Course updatedCourse = courseRepository.save(course);

        return courseMapper.toDTO(updatedCourse, 0L);
    }

    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Course not found"
                        )
                );

        try {
            courseRepository.delete(course);
            courseRepository.flush();

        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete course because students are enrolled in it"
            );
        }
    }
}
