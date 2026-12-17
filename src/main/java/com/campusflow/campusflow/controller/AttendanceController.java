
package com.campusflow.campusflow.controller;

import com.campusflow.campusflow.dto.AttendancePercentageDTO;
import com.campusflow.campusflow.dto.AttendanceRequestDTO;
import com.campusflow.campusflow.dto.AttendanceResponseDTO;
import com.campusflow.campusflow.service.AttendanceService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AttendanceResponseDTO markAttendance(
            @Valid @RequestBody AttendanceRequestDTO request
    ) {
        return attendanceService.markAttendance(request);
    }

    @GetMapping("/student/{studentId}")
    public List<AttendanceResponseDTO> getStudentAttendance(
            @PathVariable Long studentId
    ) {
        return attendanceService.getStudentAttendance(studentId);
    }

    @GetMapping("/student/{studentId}/percentage")
    public AttendancePercentageDTO getAttendancePercentage(
            @PathVariable Long studentId
    ) {
        return attendanceService.getAttendancePercentage(studentId);
    }

}
