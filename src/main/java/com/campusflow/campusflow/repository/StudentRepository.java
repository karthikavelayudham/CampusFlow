

package com.campusflow.campusflow.repository;

import com.campusflow.campusflow.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentId(String studentId);

    boolean existsByStudentId(String studentId);

    Optional<Student> findByEmail(String email);
    List<Student> findByNameContainingIgnoreCase(String name);

    List<Student> findByStudentIdContainingIgnoreCase(String studentId);

    List<Student> findByDepartmentContainingIgnoreCase(String department);
}
