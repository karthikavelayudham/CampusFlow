package com.campusflow.campusflow.repository;

import com.campusflow.campusflow.entity.Marks;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MarksRepository extends JpaRepository<Marks, Long> {

    List<Marks> findByStudent_Id(Long studentId);

    boolean existsByStudent_IdAndSubjectIgnoreCaseAndExamTypeIgnoreCase(
            Long studentId,
            String subject,
            String examType
    );
}