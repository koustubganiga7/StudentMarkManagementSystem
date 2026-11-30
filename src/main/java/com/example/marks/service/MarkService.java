package com.example.marks.service;

import java.util.List;
import com.example.marks.dto.StudentMarkDTO;

public interface MarkService {
    StudentMarkDTO addMark(StudentMarkDTO dto);
    List<StudentMarkDTO> getAllMarks();
    StudentMarkDTO getMarkById(Integer studentId);
    StudentMarkDTO updateMark(Integer studentId, StudentMarkDTO dto);
    void deleteMark(Integer studentId);
    List<StudentMarkDTO> getByThreshold(Integer minMarks);
    List<StudentMarkDTO> getBySubject(String subject);
    List<StudentMarkDTO> getTopScorers(Integer limit);
}
