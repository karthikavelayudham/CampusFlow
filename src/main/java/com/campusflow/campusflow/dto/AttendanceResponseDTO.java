
package com.campusflow.campusflow.dto;

import com.campusflow.campusflow.entity.AttendanceStatus;

import java.time.LocalDate;

public class AttendanceResponseDTO {

    private Long id;
    private Long studentId;
    private String studentName;
    private LocalDate attendanceDate;
    private AttendanceStatus status;

    public AttendanceResponseDTO(
            Long id,
            Long studentId,
            String studentName,
            LocalDate attendanceDate,
            AttendanceStatus status
    ) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.attendanceDate = attendanceDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public AttendanceStatus getStatus() {
        return status;
    }
}
