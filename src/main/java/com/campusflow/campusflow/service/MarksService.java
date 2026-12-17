
package com.campusflow.campusflow.service;

import com.campusflow.campusflow.dto.MarksRequestDTO;
import com.campusflow.campusflow.dto.MarksResponseDTO;
import com.campusflow.campusflow.entity.Marks;
import com.campusflow.campusflow.entity.Student;
import com.campusflow.campusflow.repository.MarksRepository;
import com.campusflow.campusflow.repository.StudentRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MarksService {

    private final MarksRepository marksRepository;
    private final StudentRepository studentRepository;

    public MarksService(
            MarksRepository marksRepository,
            StudentRepository studentRepository
    ) {
        this.marksRepository = marksRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public MarksResponseDTO addMarks(MarksRequestDTO request) {

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found"
                ));

        if (request.getMarksObtained() > request.getMaximumMarks()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Marks obtained cannot exceed maximum marks"
            );
        }

        if (marksRepository.existsByStudent_IdAndSubjectIgnoreCaseAndExamTypeIgnoreCase(
                request.getStudentId(),
                request.getSubject(),
                request.getExamType()
        )) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Marks already exist for this student, subject and exam type"
            );
        }

        double percentage = (request.getMarksObtained()
                / request.getMaximumMarks()) * 100;

        percentage = Math.round(percentage * 100.0) / 100.0;

        String grade = calculateGrade(percentage);

        Marks marks = new Marks();
        marks.setStudent(student);
        marks.setSubject(request.getSubject());
        marks.setExamType(request.getExamType());
        marks.setMarksObtained(request.getMarksObtained());
        marks.setMaximumMarks(request.getMaximumMarks());
        marks.setPercentage(percentage);
        marks.setGrade(grade);

        Marks savedMarks = marksRepository.save(marks);

        return convertToDTO(savedMarks);
    }

    @Transactional(readOnly = true)
    public List<MarksResponseDTO> getStudentMarks(Long studentId) {

        if (!studentRepository.existsById(studentId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Student not found"
            );
        }

        return marksRepository.findByStudent_Id(studentId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    private String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        if (percentage >= 40) return "E";
        return "F";
    }

    private MarksResponseDTO convertToDTO(Marks marks) {
        return new MarksResponseDTO(
                marks.getId(),
                marks.getStudent().getId(),
                marks.getStudent().getName(),
                marks.getSubject(),
                marks.getExamType(),
                marks.getMarksObtained(),
                marks.getMaximumMarks(),
                marks.getPercentage(),
                marks.getGrade()
        );
    }
}
