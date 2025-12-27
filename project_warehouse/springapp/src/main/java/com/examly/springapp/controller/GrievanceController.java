package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    private final GrievanceRepository grievanceRepository;

    public GrievanceController(GrievanceRepository grievanceRepository) {
        this.grievanceRepository = grievanceRepository;
    }

    // POST /api/grievances
    @PostMapping
    public ResponseEntity<?> createGrievance(@RequestBody(required = false) Grievance grievance) {
        if (grievance == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(grievanceRepository.save(grievance));
    }

    // GET /api/grievances
    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievances() {
        List<Grievance> list = grievanceRepository.findAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    // GET /api/grievances/{id}
    @GetMapping("/{id}")
    public ResponseEntity<String> getGrievanceById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Grievance not found");
    }

    // PUT /api/grievances/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(
            @PathVariable Long id,
            @RequestBody Grievance grievance) {

        grievance.setGrievanceId(id);
        return ResponseEntity.ok(grievanceRepository.save(grievance));
    }

    // DELETE /api/grievances/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrievance(@PathVariable Long id) {
        grievanceRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
