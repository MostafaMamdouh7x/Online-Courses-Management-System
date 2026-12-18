package org.project.online_courses_mgt_system.Service;
import org.project.online_courses_mgt_system.dto.StudentDto;
import org.project.online_courses_mgt_system.mapper.StudentMapper;
import org.project.online_courses_mgt_system.model.Student;
import org.project.online_courses_mgt_system.Repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(StudentMapper::toDTO)
                .toList();
    }


    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));

        return StudentMapper.toDTO(student);
    }

    public StudentDto createStudent(StudentDto dto) {

        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }

        Student student = StudentMapper.toEntity(dto);
        Student savedStudent = studentRepository.save(student);

        return StudentMapper.toDTO(savedStudent);
    }

  
    public StudentDto updateStudent(Long id, StudentDto dto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));

        if (studentRepository.existsByEmailAndIdNot(dto.getEmail(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        Student updatedStudent = studentRepository.save(student);

        return StudentMapper.toDTO(updatedStudent);
    }

    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));

        studentRepository.delete(student);
    }
}
