
package com.campusflow.campusflow.controller;

import com.campusflow.campusflow.dto.MarksRequestDTO;
import com.campusflow.campusflow.dto.MarksResponseDTO;
import com.campusflow.campusflow.service.MarksService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marks")
public class MarksController {

    private final MarksService marksService;

    public MarksController(MarksService marksService) {
        this.marksService = marksService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MarksResponseDTO addMarks(
            @Valid @RequestBody MarksRequestDTO request
    ) {
        return marksService.addMarks(request);
    }

    @GetMapping("/student/{studentId}")
    public List<MarksResponseDTO> getStudentMarks(
            @PathVariable Long studentId
    ) {
        return marksService.getStudentMarks(studentId);
    }
}

