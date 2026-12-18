package org.project.online_courses_mgt_system.controller;

import jakarta.validation.Valid;
import org.project.online_courses_mgt_system.dto.InstructorDto;
import org.project.online_courses_mgt_system.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public List<InstructorDto> getAll() {
        return instructorService.getAll();
    }

    @GetMapping("/{id}")
    public InstructorDto getById(@PathVariable Long id) {
        return instructorService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InstructorDto create(@Valid @RequestBody InstructorDto dto) {
        return instructorService.create(dto);
    }

    @PutMapping("/{id}")
    public InstructorDto update(@PathVariable Long id, @Valid @RequestBody InstructorDto dto) {
        return instructorService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        instructorService.delete(id);
    }
}