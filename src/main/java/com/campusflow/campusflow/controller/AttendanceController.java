
package com.campusflow.campusflow.controller;

import com.campusflow.campusflow.dto.AttendancePercentageDTO;
import com.campusflow.campusflow.dto.AttendanceRequestDTO;
import com.campusflow.campusflow.dto.AttendanceResponseDTO;
import com.campusflow.campusflow.dto.StudentResponseDTO;
import com.campusflow.campusflow.service.AttendanceService;
import com.campusflow.campusflow.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final StudentService studentService;

    public AttendanceController(
            AttendanceService attendanceService,
            StudentService studentService) {
        this.attendanceService = attendanceService;
        this.studentService = studentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AttendanceResponseDTO markAttendance(
            @Valid @RequestBody AttendanceRequestDTO request) {
        return attendanceService.markAttendance(request);
    }

    // Admin or existing ID-based access
    @GetMapping("/student/{studentId}")
    public List<AttendanceResponseDTO> getStudentAttendance(
            @PathVariable Long studentId) {
        return attendanceService.getStudentAttendance(studentId);
    }

    @GetMapping("/student/{studentId}/percentage")
    public AttendancePercentageDTO getAttendancePercentage(
            @PathVariable Long studentId) {
        return attendanceService.getAttendancePercentage(studentId);
    }

    // Logged-in student's own attendance
    @GetMapping("/me")
    public List<AttendanceResponseDTO> getMyAttendance(
            Authentication authentication) {

        StudentResponseDTO student =
                studentService.getMyProfile(authentication.getName());

        return attendanceService.getStudentAttendance(student.getId());
    }

    // Logged-in student's attendance percentage
    @GetMapping("/me/percentage")
    public AttendancePercentageDTO getMyAttendancePercentage(
            Authentication authentication) {

        StudentResponseDTO student =
                studentService.getMyProfile(authentication.getName());

        return attendanceService.getAttendancePercentage(student.getId());
    }
}
