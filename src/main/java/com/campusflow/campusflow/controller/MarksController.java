
package com.campusflow.campusflow.controller;

import com.campusflow.campusflow.dto.MarksRequestDTO;
import com.campusflow.campusflow.dto.MarksResponseDTO;
import com.campusflow.campusflow.dto.StudentResponseDTO;
import com.campusflow.campusflow.service.MarksService;
import com.campusflow.campusflow.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marks")
public class MarksController {

    private final MarksService marksService;
    private final StudentService studentService;

    public MarksController(
            MarksService marksService,
            StudentService studentService) {
        this.marksService = marksService;
        this.studentService = studentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MarksResponseDTO addMarks(
            @Valid @RequestBody MarksRequestDTO request
    ) {
        return marksService.addMarks(request);
    }

    // Students can view only their own marks
    @GetMapping("/me")
    public List<MarksResponseDTO> getMyMarks(
            Authentication authentication
    ) {
        StudentResponseDTO student =
                studentService.getMyProfile(authentication.getName());

        return marksService.getStudentMarks(student.getId());
    }

    // Admin can view marks of any student
    @GetMapping("/student/{studentId}")
    public List<MarksResponseDTO> getStudentMarks(
            @PathVariable Long studentId
    ) {
        return marksService.getStudentMarks(studentId);
    }
}
