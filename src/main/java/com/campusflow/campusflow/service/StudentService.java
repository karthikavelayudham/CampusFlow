
package com.campusflow.campusflow.service;

import com.campusflow.campusflow.dto.StudentRequestDTO;
import com.campusflow.campusflow.dto.StudentResponseDTO;
import com.campusflow.campusflow.entity.Student;
import com.campusflow.campusflow.entity.User;
import com.campusflow.campusflow.exception.DuplicateResourceException;
import com.campusflow.campusflow.repository.StudentRepository;
import com.campusflow.campusflow.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;

    public StudentService(
            StudentRepository studentRepository,
            UserRepository userRepository) {

        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
    }

    // Register a new student
    public StudentResponseDTO createStudent(StudentRequestDTO dto) {

        if (studentRepository.existsByStudentId(dto.getStudentId())) {
            throw new DuplicateResourceException("Student ID already exists!");
        }

        if (studentRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already exists!");
        }

        Student student = convertToEntity(dto);
        Student savedStudent = studentRepository.save(student);

        return convertToResponseDTO(savedStudent);
    }

    // Get all students
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Get students with pagination
    @Transactional(readOnly = true)
    public Page<StudentResponseDTO> getStudentsWithPagination(
            Pageable pageable) {

        return studentRepository.findAll(pageable)
                .map(this::convertToResponseDTO);
    }

    // Get student by database ID
    @Transactional(readOnly = true)
    public StudentResponseDTO getStudentById(Long id) {

        Student student = findStudentEntityById(id);
        return convertToResponseDTO(student);
    }

    // Get logged-in student's profile
    @Transactional(readOnly = true)
    public StudentResponseDTO getMyProfile(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        Student student = studentRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student profile not found. Contact administrator."
                ));

        return convertToResponseDTO(student);
    }

    // Delete student
    public void deleteStudent(Long id) {

        Student student = findStudentEntityById(id);
        studentRepository.delete(student);
    }

    // Update student details
    public StudentResponseDTO updateStudent(
            Long id, StudentRequestDTO dto) {

        Student existingStudent = findStudentEntityById(id);

        if (!existingStudent.getStudentId().equals(dto.getStudentId())
                && studentRepository.existsByStudentId(dto.getStudentId())) {
            throw new DuplicateResourceException(
                    "Student ID already exists!");
        }

        if (!existingStudent.getEmail().equals(dto.getEmail())
                && studentRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new DuplicateResourceException(
                    "Email already exists!");
        }

        existingStudent.setStudentId(dto.getStudentId());
        existingStudent.setName(dto.getName());
        existingStudent.setEmail(dto.getEmail());
        existingStudent.setAge(dto.getAge());
        existingStudent.setDepartment(dto.getDepartment());
        existingStudent.setPhoneNumber(dto.getPhoneNumber());

        Student updatedStudent = studentRepository.save(existingStudent);

        return convertToResponseDTO(updatedStudent);
    }

    // Find student entity by database ID
    private Student findStudentEntityById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found with ID: " + id
                ));
    }

    // Convert DTO to Entity
    private Student convertToEntity(StudentRequestDTO dto) {

        Student student = new Student();

        student.setStudentId(dto.getStudentId());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
        student.setDepartment(dto.getDepartment());
        student.setPhoneNumber(dto.getPhoneNumber());

        return student;
    }

    // Convert Entity to Response DTO
    private StudentResponseDTO convertToResponseDTO(Student student) {

        return new StudentResponseDTO(
                student.getId(),
                student.getStudentId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getDepartment(),
                student.getPhoneNumber()
        );
    }

    // Search students by name
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> searchByName(String name) {

        return studentRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Search students by student ID
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> searchByStudentId(String studentId) {

        return studentRepository
                .findByStudentIdContainingIgnoreCase(studentId)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Search students by department
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> searchByDepartment(String department) {

        return studentRepository
                .findByDepartmentContainingIgnoreCase(department)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }
}
