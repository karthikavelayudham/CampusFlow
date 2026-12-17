
package com.campusflow.campusflow.service;

import com.campusflow.campusflow.dto.AttendanceRequestDTO;
import com.campusflow.campusflow.dto.AttendanceResponseDTO;
import com.campusflow.campusflow.dto.AttendancePercentageDTO;
import com.campusflow.campusflow.entity.Attendance;
import com.campusflow.campusflow.entity.AttendanceStatus;
import com.campusflow.campusflow.entity.Student;
import com.campusflow.campusflow.repository.AttendanceRepository;
import com.campusflow.campusflow.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AttendanceServiceTest {

    @Mock
    private AttendanceRepository attendanceRepository;

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private AttendanceService attendanceService;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(4L);
        student.setName("Test Student");
        student.setStudentId("CF202601");
    }

    @Test
    void markAttendanceSuccessfully() {

        AttendanceRequestDTO request = new AttendanceRequestDTO();
        request.setStudentId(4L);
        request.setAttendanceDate(LocalDate.of(2026, 12, 17));
        request.setStatus(AttendanceStatus.PRESENT);

        when(studentRepository.findById(4L))
                .thenReturn(Optional.of(student));

        when(attendanceRepository.existsByStudentAndAttendanceDate(
                student, request.getAttendanceDate()))
                .thenReturn(false);

        when(attendanceRepository.save(any(Attendance.class)))
                .thenAnswer(invocation -> {
                    Attendance attendance = invocation.getArgument(0);
                    attendance.setId(1L);
                    return attendance;
                });

        AttendanceResponseDTO response =
                attendanceService.markAttendance(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals(4L, response.getStudentId());

        verify(attendanceRepository, times(1))
                .save(any(Attendance.class));
    }

    @Test
    void shouldRejectDuplicateAttendance() {

        AttendanceRequestDTO request = new AttendanceRequestDTO();
        request.setStudentId(4L);
        request.setAttendanceDate(LocalDate.of(2026, 12, 17));
        request.setStatus(AttendanceStatus.PRESENT);

        when(studentRepository.findById(4L))
                .thenReturn(Optional.of(student));

        when(attendanceRepository.existsByStudentAndAttendanceDate(
                student, request.getAttendanceDate()))
                .thenReturn(true);

        assertThrows(
                org.springframework.web.server.ResponseStatusException.class,
                () -> attendanceService.markAttendance(request)
        );

        verify(attendanceRepository, never())
                .save(any(Attendance.class));
    }

    @Test
    void shouldReturnNotFoundWhenStudentDoesNotExist() {

        AttendanceRequestDTO request = new AttendanceRequestDTO();
        request.setStudentId(999L);
        request.setAttendanceDate(LocalDate.of(2026, 12, 17));
        request.setStatus(AttendanceStatus.PRESENT);

        when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                org.springframework.web.server.ResponseStatusException.class,
                () -> attendanceService.markAttendance(request)
        );

        verify(attendanceRepository, never())
                .save(any(Attendance.class));
    }

    @Test
    void shouldCalculateAttendancePercentage() {

        when(studentRepository.findById(4L))
                .thenReturn(Optional.of(student));

        when(attendanceRepository.countByStudentId(4L))
                .thenReturn(10L);

        when(attendanceRepository.countByStudentIdAndStatus(
                4L, AttendanceStatus.PRESENT))
                .thenReturn(8L);

        AttendancePercentageDTO response =
                attendanceService.getAttendancePercentage(4L);

        assertNotNull(response);
        assertEquals(10L, response.getTotalDays());
        assertEquals(8L, response.getPresentDays());
        assertEquals(2L, response.getAbsentDays());
        assertEquals(80.0, response.getAttendancePercentage());
    }

    @Test
    void shouldReturnZeroPercentageWhenNoAttendanceExists() {

        when(studentRepository.findById(4L))
                .thenReturn(Optional.of(student));

        when(attendanceRepository.countByStudentId(4L))
                .thenReturn(0L);

        when(attendanceRepository.countByStudentIdAndStatus(
                4L, AttendanceStatus.PRESENT))
                .thenReturn(0L);

        AttendancePercentageDTO response =
                attendanceService.getAttendancePercentage(4L);

        assertEquals(0.0, response.getAttendancePercentage());
    }
}
