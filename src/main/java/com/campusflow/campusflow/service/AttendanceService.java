
package com.campusflow.campusflow.service;

import com.campusflow.campusflow.dto.AttendancePercentageDTO;
import com.campusflow.campusflow.dto.AttendanceRequestDTO;
import com.campusflow.campusflow.dto.AttendanceResponseDTO;
import com.campusflow.campusflow.entity.Attendance;
import com.campusflow.campusflow.entity.AttendanceStatus;
import com.campusflow.campusflow.entity.Student;
import com.campusflow.campusflow.repository.AttendanceRepository;
import com.campusflow.campusflow.repository.StudentRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;

    public AttendanceService(
            AttendanceRepository attendanceRepository,
            StudentRepository studentRepository
    ) {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public AttendanceResponseDTO markAttendance(AttendanceRequestDTO request) {

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found"
                ));

        if (attendanceRepository.existsByStudentAndAttendanceDate(
                student, request.getAttendanceDate())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Attendance already marked for this student on this date"
            );
        }

        Attendance attendance = new Attendance();

        attendance.setStudent(student);
        attendance.setAttendanceDate(request.getAttendanceDate());
        attendance.setStatus(request.getStatus());

        Attendance savedAttendance = attendanceRepository.save(attendance);

        return convertToDTO(savedAttendance);
    }

    @Transactional(readOnly = true)
    public List<AttendanceResponseDTO> getStudentAttendance(Long studentId) {

        if (!studentRepository.existsById(studentId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Student not found"
            );
        }

        return attendanceRepository.findByStudentId(studentId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    private AttendanceResponseDTO convertToDTO(Attendance attendance) {

        return new AttendanceResponseDTO(
                attendance.getId(),
                attendance.getStudent().getId(),
                attendance.getStudent().getName(),
                attendance.getAttendanceDate(),
                attendance.getStatus()
        );
    }

    @Transactional(readOnly = true)
    public AttendancePercentageDTO getAttendancePercentage(Long studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found"
                ));

        long totalDays = attendanceRepository.countByStudentId(studentId);

        long presentDays = attendanceRepository.countByStudentIdAndStatus(
                studentId,
                AttendanceStatus.PRESENT
        );

        long absentDays = totalDays - presentDays;

        double percentage = totalDays == 0
                ? 0.0
                : (presentDays * 100.0) / totalDays;

        percentage = Math.round(percentage * 100.0) / 100.0;

        return new AttendancePercentageDTO(
                student.getId(),
                student.getName(),
                totalDays,
                presentDays,
                absentDays,
                percentage
        );
    }

}
