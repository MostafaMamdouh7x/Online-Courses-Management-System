package org.project.online_courses_mgt_system.service;

import lombok.RequiredArgsConstructor;
import org.project.online_courses_mgt_system.dto.EnrollmentDto;
import org.project.online_courses_mgt_system.exception.BusinessLogicException;
import org.project.online_courses_mgt_system.exception.NotFoundException;
import org.project.online_courses_mgt_system.mapper.EnrollmentMapper;
import org.project.online_courses_mgt_system.model.Course;
import org.project.online_courses_mgt_system.model.Enrollment;
import org.project.online_courses_mgt_system.model.Student;
import org.project.online_courses_mgt_system.repository.CourseJPARepository;
import org.project.online_courses_mgt_system.repository.EnrollmentJPARepository;
import org.project.online_courses_mgt_system.repository.StudentJPARepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class EnrollmentService {
    private final EnrollmentJPARepository enrollmentJPARepository;
    private final StudentJPARepository studentJPARepository;
    private final CourseJPARepository courseJPARepository;
    private final EnrollmentMapper enrollmentMapper;
    public EnrollmentDto getEnrollmentById(Long id){
           Optional<Enrollment> enrollment= enrollmentJPARepository.findById(id);
           return enrollmentMapper.toDTO(enrollment.orElseThrow(()->new NotFoundException("enrollment not found")));
    }

    public List<EnrollmentDto> getAllEnrollments(){
        List<Enrollment> enrollments= enrollmentJPARepository.findAll();
        return  enrollments.stream().map(enrollmentMapper::toDTO).toList();
    }

    public void addEnrollment(EnrollmentDto enrollmentDto){
        boolean isExistEnrollment = enrollmentJPARepository.existsByCourseIdAndStudentId(enrollmentDto.getCourseId(),enrollmentDto.getStudentId());
        if(isExistEnrollment){
            throw new BusinessLogicException("enrollment already exists");
        }
        enrollmentDto.setEnrolled_on(new Date());
        enrollmentDto.setProgress(0);
        Student student = studentJPARepository.findById(enrollmentDto.getStudentId()).orElseThrow(() -> new NotFoundException("student not found"));
        Course course   = courseJPARepository.findById(enrollmentDto.getCourseId()).orElseThrow(() -> new NotFoundException("course not found"));
        Enrollment enrollment = enrollmentMapper.toEntity(enrollmentDto,student,course);
        enrollmentJPARepository.save(enrollment);
    }

    public void deleteEnrollment(Long id){
        Enrollment enrollment = enrollmentJPARepository.findById(id).orElseThrow(() -> new NotFoundException("enrollment not found"));
        enrollmentJPARepository.deleteById(id);
    }
   public void updateEnrollment(Long id,EnrollmentDto enrollmentDto){
       Enrollment enrollment = enrollmentJPARepository.findById(id).orElseThrow(() -> new NotFoundException("enrollment not found"));
       if(enrollmentDto.getProgress()<enrollment.getProgress()){
            throw  new BusinessLogicException(" progress can't be decreased");
        }
       Student student = studentJPARepository.findById(enrollmentDto.getStudentId()).orElseThrow(() -> new NotFoundException("student not found"));
       Course course   = courseJPARepository.findById(enrollmentDto.getCourseId()).orElseThrow(() -> new NotFoundException("course not found"));
       Enrollment updatedEnrollment = enrollmentMapper.toEntity(enrollmentDto,student,course);

       updatedEnrollment.setId(id);
       updatedEnrollment.setEnrolled_on(enrollment.getEnrolled_on());
       enrollmentJPARepository.save(updatedEnrollment);
   }
}
