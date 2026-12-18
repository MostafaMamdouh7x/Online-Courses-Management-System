package org.project.online_courses_mgt_system.service;
import lombok.RequiredArgsConstructor;
import org.project.online_courses_mgt_system.dto.StudentDto;
import org.project.online_courses_mgt_system.exception.BusinessLogicException;
import org.project.online_courses_mgt_system.exception.NotFoundException;
import org.project.online_courses_mgt_system.mapper.StudentMapper;
import org.project.online_courses_mgt_system.model.Student;
import org.project.online_courses_mgt_system.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    // Get all students
    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toDTO)
                .toList();
    }


    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));

        return studentMapper.toDTO(student);
    }

    public StudentDto createStudent(StudentDto dto) {

        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessLogicException( "Email already exists");
        }

        Student student = studentMapper.toEntity(dto);
        Student savedStudent = studentRepository.save(student);

        return studentMapper.toDTO(savedStudent);
    }

  
    public StudentDto updateStudent(Long id, StudentDto dto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));

        if (studentRepository.existsByEmailAndIdNot(dto.getEmail(), id)) {
            throw new BusinessLogicException("Email already exists");
        }

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        Student updatedStudent = studentRepository.save(student);

        return studentMapper.toDTO(updatedStudent);
    }

    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));

        studentRepository.delete(student);
    }
}
