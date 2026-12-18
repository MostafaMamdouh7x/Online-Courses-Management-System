package org.project.online_courses_mgt_system.repository;

import org.project.online_courses_mgt_system.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {

}