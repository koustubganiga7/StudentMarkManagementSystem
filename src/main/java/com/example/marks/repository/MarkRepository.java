package com.example.marks.repository;

import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.marks.entity.StudentMark;

public interface MarkRepository extends JpaRepository<StudentMark, Integer> {
    List<StudentMark> findByMarksGreaterThanEqual(Integer minMarks);
    List<StudentMark> findBySubjectIgnoreCase(String subject);

    // Pageable controls the requested top-N count dynamically.
    List<StudentMark> findAllByOrderByMarksDesc(Pageable pageable);
}
