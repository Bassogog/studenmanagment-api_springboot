package com.studentmanagment.demo.controller;

import com.studentmanagment.demo.model.Level;
import com.studentmanagment.demo.repository.LevelRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/levels")
public class LevelController {

    private final LevelRepository levelRepository;

    public LevelController(LevelRepository levelRepository) {
        this.levelRepository = levelRepository;
    }

    @GetMapping
    public List<Level> getAllLevels() {
        return levelRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Level> getLevelById(@PathVariable Long id) {
        return levelRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Level createLevel(@RequestBody Level level) {
        return levelRepository.save(level);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Level> updateLevel(@PathVariable Long id, @RequestBody Level levelDetails) {
        return levelRepository.findById(id)
                .map(level -> {
                    level.setDescription(levelDetails.getDescription());
                    return ResponseEntity.ok(levelRepository.save(level));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLevel(@PathVariable Long id) {
        if (!levelRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        levelRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
