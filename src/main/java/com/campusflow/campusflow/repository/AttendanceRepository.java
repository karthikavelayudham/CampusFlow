
package com.campusflow.campusflow.repository;

import com.campusflow.campusflow.entity.Attendance;
import com.campusflow.campusflow.entity.AttendanceStatus;
import com.campusflow.campusflow.entity.Student;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByStudentId(Long studentId);

    List<Attendance> findByStudentIdAndAttendanceDate(
            Long studentId,
            LocalDate attendanceDate
    );

    Optional<Attendance> findByStudentIdAndAttendanceDateAndIdNot(
            Long studentId,
            LocalDate attendanceDate,
            Long id
    );

    boolean existsByStudentAndAttendanceDate(
            Student student,
            LocalDate attendanceDate
    );

    long countByStudentIdAndStatus(
            Long studentId,
            AttendanceStatus status
    );

    long countByStudentId(Long studentId);

}
