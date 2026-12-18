package org.project.online_courses_mgt_system.controller;

import lombok.RequiredArgsConstructor;
import org.project.online_courses_mgt_system.dto.EnrollmentDto;
import org.project.online_courses_mgt_system.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    @GetMapping("")
    public ResponseEntity<List<EnrollmentDto>> getAllEnrollments(){
        List<EnrollmentDto> allEnrollments = enrollmentService.getAllEnrollments();
        return ResponseEntity.ok().body(allEnrollments);
    }
    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentDto> getEnrollmentById(@PathVariable("id") Long id){
        EnrollmentDto enrollmentById = enrollmentService.getEnrollmentById(id);
        return  ResponseEntity.ok().body(enrollmentById);
    }
    @PostMapping("")
    public ResponseEntity<Void>  adEnrollment(@RequestBody EnrollmentDto enrollmentDto){
        enrollmentService.addEnrollment(enrollmentDto);
        return  ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollmentById(@PathVariable("id") Long id){
        enrollmentService.deleteEnrollment(id);
        return  ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}/progress")
    public ResponseEntity<Void> updateEnrollmentById(@PathVariable("id") Long id, @RequestBody EnrollmentDto enrollmentDto){
        enrollmentService.updateEnrollment(id, enrollmentDto);
        return  ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
