package org.project.online_courses_mgt_system.service;

import lombok.RequiredArgsConstructor;
import org.project.online_courses_mgt_system.dto.InstructorDto;
import org.project.online_courses_mgt_system.exception.NotFoundException;
import org.project.online_courses_mgt_system.mapper.InstructorMapper;
import org.project.online_courses_mgt_system.model.Instructor;
import org.project.online_courses_mgt_system.repository.InstructorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class InstructorService {

    private final InstructorRepository instructorRepository;
    private final InstructorMapper instructorMapper;
    public List<InstructorDto> getAll() {
        List<Instructor> instructors = instructorRepository.findAll();
        List<InstructorDto> result = new ArrayList<>();
        for (Instructor i : instructors) {
            result.add(instructorMapper.toDTO(i));
        }
        return result;
    }

    public InstructorDto getById(Long id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException( "Instructor not found with id "));
        return instructorMapper.toDTO(instructor);
    }

    public InstructorDto create(InstructorDto dto) {
        Instructor saved = instructorRepository.save(instructorMapper.toEntity(dto));
        return instructorMapper.toDTO(saved);
    }

    public InstructorDto update(Long id, InstructorDto dto) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException( "Instructor not found with id "));
        instructor.setName(dto.getName());
        instructor.setEmail(dto.getEmail());
        return instructorMapper.toDTO(instructorRepository.save(instructor));
    }

    public void delete(Long id) {
        if (!instructorRepository.existsById(id)) {
            throw new NotFoundException( "Instructor not found  " );
        }
        instructorRepository.deleteById(id);
    }
}