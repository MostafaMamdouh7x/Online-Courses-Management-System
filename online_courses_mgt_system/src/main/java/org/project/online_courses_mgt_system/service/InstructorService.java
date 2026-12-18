package org.project.online_courses_mgt_system.service;

import org.project.online_courses_mgt_system.dto.InstructorDto;
import org.project.online_courses_mgt_system.mapper.InstructorMapper;
import org.project.online_courses_mgt_system.model.Instructor;
import org.project.online_courses_mgt_system.repository.InstructorRepository;
import org.springframework.stereotype.Service;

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
}