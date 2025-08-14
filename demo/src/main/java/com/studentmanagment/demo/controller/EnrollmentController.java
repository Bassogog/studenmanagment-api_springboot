package com.studentmanagment.demo.controller;

import com.studentmanagment.demo.EnrollmentDTO.EnrollmentDTO;
import com.studentmanagment.demo.model.Enrollment;
import com.studentmanagment.demo.repository.EnrollmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentController(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    @GetMapping
    public List<EnrollmentDTO> getAllEnrollments() {
        List<Enrollment> enrollments = enrollmentRepository.findAll();
        return enrollments.stream().map(e -> {
            EnrollmentDTO dto = new EnrollmentDTO();
            dto.id = e.getId();
            dto.startDate = e.getStartDate() != null ? e.getStartDate().toString() : null;
            dto.endDate = e.getEndDate() != null ? e.getEndDate().toString() : null;

            if (e.getLevel() != null) {
                EnrollmentDTO.LevelDTO levelDTO = new EnrollmentDTO.LevelDTO();
                levelDTO.id = e.getLevel().getId();
                levelDTO.description = e.getLevel().getDescription();
                dto.level = levelDTO;
            }

            if (e.getSpecialty() != null) {
                EnrollmentDTO.SpecialtyDTO spDTO = new EnrollmentDTO.SpecialtyDTO();
                spDTO.id = e.getSpecialty().getId();
                spDTO.name = e.getSpecialty().getName();
                dto.specialty = spDTO;
            }

            if (e.getStudent() != null) {
                EnrollmentDTO.StudentDTO stDTO = new EnrollmentDTO.StudentDTO();
                stDTO.id = e.getStudent().getId();
                stDTO.firstName = e.getStudent().getFirstName();
                stDTO.lastName = e.getStudent().getLastName();
                dto.student = stDTO;
            }

            return dto;
        }).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enrollment> getEnrollmentById(@PathVariable Long id) {
        return enrollmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Enrollment createEnrollment(@RequestBody Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enrollment> updateEnrollment(@PathVariable Long id, @RequestBody Enrollment enrollmentDetails) {
        return enrollmentRepository.findById(id)
                .map(enrollment -> {
                    enrollment.setStartDate(enrollmentDetails.getStartDate());
                    enrollment.setEndDate(enrollmentDetails.getEndDate());
                    enrollment.setLevel(enrollmentDetails.getLevel());
                    enrollment.setSpecialty(enrollmentDetails.getSpecialty());
                    enrollment.setStudent(enrollmentDetails.getStudent());
                    return ResponseEntity.ok(enrollmentRepository.save(enrollment));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(@PathVariable Long id) {
        if (!enrollmentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        enrollmentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
