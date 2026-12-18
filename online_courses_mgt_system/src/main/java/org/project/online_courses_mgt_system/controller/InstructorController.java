package org.project.online_courses_mgt_system.controller;

import org.project.online_courses_mgt_system.dto.InstructorDto;
import org.project.online_courses_mgt_system.service.InstructorService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController<InstructorService> {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public List<InstructorDto> getAll() {
        return instructorService.getAll();
    }
}