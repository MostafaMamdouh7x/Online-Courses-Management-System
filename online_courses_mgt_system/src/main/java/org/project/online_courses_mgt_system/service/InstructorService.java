package org.project.online_courses_mgt_system.service;

import org.project.online_courses_mgt_system.dto.InstructorDto;
import org.project.online_courses_mgt_system.mapper.InstructorMapper;
import org.project.online_courses_mgt_system.model.Instructor;
import org.project.online_courses_mgt_system.repository.InstructorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public List<InstructorDto> getAll() {
        List<Instructor> instructors = instructorRepository.findAll();
        List<InstructorDto> result = new ArrayList<>();
        for (Instructor i : instructors) {
            result.add(InstructorMapper.toDTO(i));
        }
        return result;
    }

    public InstructorDto getById(Long id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Instructor not found with id " + id));
        return InstructorMapper.toDTO(instructor);
    }

    public InstructorDto create(InstructorDto dto) {
        Instructor saved = instructorRepository.save(InstructorMapper.toEntity(dto));
        return InstructorMapper.toDTO(saved);
    }

    public InstructorDto update(Long id, InstructorDto dto) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Instructor not found with id " + id));
        instructor.setName(dto.getName());
        instructor.setEmail(dto.getEmail());
        return InstructorMapper.toDTO(instructorRepository.save(instructor));
    }

    public void delete(Long id) {
        if (!instructorRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Instructor not found with id " + id);
        }
        instructorRepository.deleteById(id);
    }
}