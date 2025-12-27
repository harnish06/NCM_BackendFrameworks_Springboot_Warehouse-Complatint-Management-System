package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    private final GrievanceCategoryRepository categoryRepository;

    public GrievanceCategoryController(GrievanceCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // POST
    @PostMapping
    public ResponseEntity<GrievanceCategory> addCategory(@RequestBody GrievanceCategory category) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(categoryRepository.save(category));
    }

    // GET all
    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAll() {
        return ResponseEntity.ok(categoryRepository.findAll());
    }

    // GET by id
    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                categoryRepository.findById(id).orElseThrow()
        );
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> update(
            @PathVariable Long id,
            @RequestBody GrievanceCategory category) {

        category.setCategoryId(id);
        return ResponseEntity.ok(categoryRepository.save(category));
    }

    // SEARCH
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> search(@PathVariable String keyword) {
        return ResponseEntity.ok(
                categoryRepository.findByCategoryNameContainingIgnoreCase(keyword)
        );
    }
}
