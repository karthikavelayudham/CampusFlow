
package com.campusflow.campusflow.controller;

import com.campusflow.campusflow.dto.StudentRequestDTO;
import com.campusflow.campusflow.dto.StudentResponseDTO;
import com.campusflow.campusflow.service.StudentService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Get logged-in student's profile
    @GetMapping("/me")
    public ResponseEntity<StudentResponseDTO> getMyProfile(
            Authentication authentication) {

        return ResponseEntity.ok(
                studentService.getMyProfile(authentication.getName()));
    }

    // Register a new student
    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(
            @Valid @RequestBody StudentRequestDTO dto) {

        StudentResponseDTO savedStudent =
                studentService.createStudent(dto);

        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // Get all students
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // Update student details
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDTO dto) {

        return ResponseEntity.ok(studentService.updateStudent(id, dto));
    }

    // Pagination and sorting
    @GetMapping("/page")
    public ResponseEntity<Page<StudentResponseDTO>> getStudentsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(
                studentService.getStudentsWithPagination(pageable));
    }

    // Search by name
    @GetMapping("/search/name")
    public ResponseEntity<List<StudentResponseDTO>> searchByName(
            @RequestParam String name) {

        return ResponseEntity.ok(studentService.searchByName(name));
    }

    // Search by student ID
    @GetMapping("/search/studentId")
    public ResponseEntity<List<StudentResponseDTO>> searchByStudentId(
            @RequestParam String studentId) {

        return ResponseEntity.ok(
                studentService.searchByStudentId(studentId));
    }

    // Search by department
    @GetMapping("/search/department")
    public ResponseEntity<List<StudentResponseDTO>> searchByDepartment(
            @RequestParam String department) {

        return ResponseEntity.ok(
                studentService.searchByDepartment(department));
    }
}
