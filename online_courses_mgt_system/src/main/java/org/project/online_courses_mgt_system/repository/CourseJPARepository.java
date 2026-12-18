package org.project.online_courses_mgt_system.repository;

import org.project.online_courses_mgt_system.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseJPARepository extends JpaRepository<Course,Long> {
}
