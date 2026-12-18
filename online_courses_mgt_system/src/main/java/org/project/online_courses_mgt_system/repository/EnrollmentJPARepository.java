package org.project.online_courses_mgt_system.repository;

import org.project.online_courses_mgt_system.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollmentJPARepository extends JpaRepository <Enrollment,Long>{
    boolean existsByCourseIdAndStudentId(Long courseId, Long studentId);
}
