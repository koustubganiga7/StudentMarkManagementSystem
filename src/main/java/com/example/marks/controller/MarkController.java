package com.example.marks.controller;

import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import com.example.marks.dto.StudentMarkDTO;
import com.example.marks.service.MarkService;

@RestController
@RequestMapping("/api/v1/marks")
public class MarkController {
    private final MarkService service;

    public MarkController(MarkService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<StudentMarkDTO> addMark(@RequestBody StudentMarkDTO dto) {
        StudentMarkDTO saved = service.addMark(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getStudentId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<StudentMarkDTO>> getAllMarks() {
        return ResponseEntity.ok(service.getAllMarks());
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<StudentMarkDTO> getMarkById(@PathVariable Integer studentId) {
        return ResponseEntity.ok(service.getMarkById(studentId));
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<StudentMarkDTO> updateMark(@PathVariable Integer studentId,
                                                      @RequestBody StudentMarkDTO dto) {
        return ResponseEntity.ok(service.updateMark(studentId, dto));
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<Void> deleteMark(@PathVariable Integer studentId) {
        service.deleteMark(studentId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/reports/threshold")
    public ResponseEntity<List<StudentMarkDTO>> threshold(@RequestParam Integer minMarks) {
        return ResponseEntity.ok(service.getByThreshold(minMarks));
    }

    @GetMapping("/reports/subject")
    public ResponseEntity<List<StudentMarkDTO>> subject(@RequestParam String subject) {
        return ResponseEntity.ok(service.getBySubject(subject));
    }

    @GetMapping("/reports/top")
    public ResponseEntity<List<StudentMarkDTO>> topScorers(@RequestParam Integer limit) {
        return ResponseEntity.ok(service.getTopScorers(limit));
    }
}
