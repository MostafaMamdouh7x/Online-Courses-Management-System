package org.project.online_courses_mgt_system.repository;

import org.project.online_courses_mgt_system.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

    long countByInstructor_Id(Long instructorId);

}