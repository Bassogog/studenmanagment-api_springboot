package com.studentmanagment.demo.controller;

import com.studentmanagment.demo.model.Specialty;
import com.studentmanagment.demo.repository.SpecialtyRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/specialties")
public class SpecialtyController {

    private final SpecialtyRepository specialtyRepository;

    public SpecialtyController(SpecialtyRepository specialtyRepository) {
        this.specialtyRepository = specialtyRepository;
    }

    @GetMapping
    public List<Specialty> getAllSpecialties() {
        return specialtyRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Specialty> getSpecialtyById(@PathVariable Long id) {
        return specialtyRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Specialty createSpecialty(@RequestBody Specialty specialty) {
        return specialtyRepository.save(specialty);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Specialty> updateSpecialty(@PathVariable Long id, @RequestBody Specialty specialtyDetails) {
        return specialtyRepository.findById(id)
                .map(specialty -> {
                    specialty.setName(specialtyDetails.getName());
                    specialty.setDescription(specialtyDetails.getDescription());
                    return ResponseEntity.ok(specialtyRepository.save(specialty));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpecialty(@PathVariable Long id) {
        if (!specialtyRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        specialtyRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
