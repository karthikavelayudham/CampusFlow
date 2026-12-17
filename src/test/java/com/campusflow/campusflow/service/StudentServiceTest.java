
package com.campusflow.campusflow.service;

import com.campusflow.campusflow.dto.StudentRequestDTO;
import com.campusflow.campusflow.dto.StudentResponseDTO;
import com.campusflow.campusflow.entity.Student;
import com.campusflow.campusflow.repository.StudentRepository;
import com.campusflow.campusflow.exception.DuplicateResourceException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student;
    private StudentRequestDTO request;

    @BeforeEach
    void setUp() {

        student = new Student();
        student.setId(1L);
        student.setStudentId("CF202601");
        student.setName("Test Student");
        student.setEmail("test@gmail.com");
        student.setAge(21);
        student.setDepartment("CSE");
        student.setPhoneNumber("9876543210");

        request = new StudentRequestDTO();
        request.setStudentId("CF202601");
        request.setName("Test Student");
        request.setEmail("test@gmail.com");
        request.setAge(21);
        request.setDepartment("CSE");
        request.setPhoneNumber("9876543210");
    }

    @Test
    void createStudentSuccessfully() {

        when(studentRepository.existsByStudentId("CF202601"))
                .thenReturn(false);

        when(studentRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.empty());

        when(studentRepository.save(any(Student.class)))
                .thenReturn(student);

        StudentResponseDTO response =
                studentService.createStudent(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Test Student", response.getName());
        assertEquals("CF202601", response.getStudentId());

        verify(studentRepository, times(1))
                .save(any(Student.class));
    }

    @Test
    void shouldRejectDuplicateStudentId() {

        when(studentRepository.existsByStudentId("CF202601"))
                .thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> studentService.createStudent(request)
        );

        verify(studentRepository, never())
                .save(any(Student.class));
    }

    @Test
    void shouldRejectDuplicateEmail() {

        when(studentRepository.existsByStudentId("CF202601"))
                .thenReturn(false);

        when(studentRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(student));

        assertThrows(
                DuplicateResourceException.class,
                () -> studentService.createStudent(request)
        );

        verify(studentRepository, never())
                .save(any(Student.class));
    }

    @Test
    void getStudentByIdSuccessfully() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        StudentResponseDTO response =
                studentService.getStudentById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Test Student", response.getName());
    }

    @Test
    void shouldThrowExceptionWhenStudentNotFound() {

        when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                org.springframework.web.server.ResponseStatusException.class,
                () -> studentService.getStudentById(999L)
        );
    }

    @Test
    void updateStudentSuccessfully() {

        StudentRequestDTO updateRequest = new StudentRequestDTO();
        updateRequest.setStudentId("CF202601");
        updateRequest.setName("Updated Student");
        updateRequest.setEmail("test@gmail.com");
        updateRequest.setAge(22);
        updateRequest.setDepartment("IT");
        updateRequest.setPhoneNumber("9876543210");

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(studentRepository.save(any(Student.class)))
                .thenReturn(student);

        StudentResponseDTO response =
                studentService.updateStudent(1L, updateRequest);

        assertNotNull(response);
        assertEquals("Updated Student", response.getName());
        assertEquals(22, response.getAge());
        assertEquals("IT", response.getDepartment());
    }

    @Test
    void deleteStudentSuccessfully() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        studentService.deleteStudent(1L);

        verify(studentRepository, times(1))
                .delete(student);
    }

    @Test
    void getAllStudentsSuccessfully() {

        when(studentRepository.findAll())
                .thenReturn(List.of(student));

        List<StudentResponseDTO> response =
                studentService.getAllStudents();

        assertEquals(1, response.size());
        assertEquals("Test Student", response.get(0).getName());
    }
}
