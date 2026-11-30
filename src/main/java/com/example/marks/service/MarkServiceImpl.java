package com.example.marks.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.marks.dto.StudentMarkDTO;
import com.example.marks.entity.StudentMark;
import com.example.marks.exception.ResourceNotFoundException;
import com.example.marks.repository.MarkRepository;

@Service
@Transactional
public class MarkServiceImpl implements MarkService {
    private final MarkRepository repository;

    public MarkServiceImpl(MarkRepository repository) {
        this.repository = repository;
    }

    @Override
    public StudentMarkDTO addMark(StudentMarkDTO dto) {
        validate(dto);
        StudentMark entity = toEntity(dto);
        entity.setStudentId(null);
        return toDto(repository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getAllMarks() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public StudentMarkDTO getMarkById(Integer studentId) {
        return toDto(findEntity(studentId));
    }

    @Override
    public StudentMarkDTO updateMark(Integer studentId, StudentMarkDTO dto) {
        validate(dto);
        StudentMark existing = findEntity(studentId);
        existing.setStudentName(dto.getStudentName().trim());
        existing.setSubject(dto.getSubject().trim());
        existing.setMarks(dto.getMarks());
        existing.setExamDate(dto.getExamDate());
        return toDto(repository.save(existing));
    }

    @Override
    public void deleteMark(Integer studentId) {
        repository.delete(findEntity(studentId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getByThreshold(Integer minMarks) {
        if (minMarks == null || minMarks < 0 || minMarks > 100) {
            throw new IllegalArgumentException("minMarks must be between 0 and 100");
        }
        return repository.findByMarksGreaterThanEqual(minMarks).stream()
                .map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getBySubject(String subject) {
        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("subject must not be blank");
        }
        return repository.findBySubjectIgnoreCase(subject.trim()).stream()
                .map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getTopScorers(Integer limit) {
        if (limit == null || limit < 1 || limit > 100) {
            throw new IllegalArgumentException("limit must be between 1 and 100");
        }
        return repository.findAllByOrderByMarksDesc(PageRequest.of(0, limit)).stream()
                .map(this::toDto).collect(Collectors.toList());
    }

    private StudentMark findEntity(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student mark not found with ID: " + id));
    }

    private void validate(StudentMarkDTO dto) {
        if (dto == null) throw new IllegalArgumentException("Request body is required");
        if (dto.getStudentName() == null || dto.getStudentName().isBlank())
            throw new IllegalArgumentException("Student name must not be blank");
        if (dto.getStudentName().trim().length() > 100)
            throw new IllegalArgumentException("Student name must be at most 100 characters");
        if (dto.getSubject() == null || dto.getSubject().isBlank())
            throw new IllegalArgumentException("Subject must not be blank");
        if (dto.getSubject().trim().length() > 50)
            throw new IllegalArgumentException("Subject must be at most 50 characters");
        if (dto.getMarks() == null || dto.getMarks() < 0 || dto.getMarks() > 100)
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        if (dto.getExamDate() == null)
            throw new IllegalArgumentException("Exam date is required");
    }

    private StudentMark toEntity(StudentMarkDTO dto) {
        return new StudentMark(dto.getStudentId(),
                dto.getStudentName().trim(), dto.getSubject().trim(),
                dto.getMarks(), dto.getExamDate());
    }

    private StudentMarkDTO toDto(StudentMark entity) {
        StudentMarkDTO dto = new StudentMarkDTO();
        dto.setStudentId(entity.getStudentId());
        dto.setStudentName(entity.getStudentName());
        dto.setSubject(entity.getSubject());
        dto.setMarks(entity.getMarks());
        dto.setExamDate(entity.getExamDate());
        return dto;
    }
}
