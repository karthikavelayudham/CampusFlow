
package com.campusflow.campusflow.service;

import com.campusflow.campusflow.dto.MarksRequestDTO;
import com.campusflow.campusflow.dto.MarksResponseDTO;
import com.campusflow.campusflow.entity.Marks;
import com.campusflow.campusflow.entity.Student;
import com.campusflow.campusflow.repository.MarksRepository;
import com.campusflow.campusflow.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MarksServiceTest {

    @Mock
    private MarksRepository marksRepository;

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private MarksService marksService;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(4L);
        student.setName("Test Student");
        student.setStudentId("CF202601");
    }

    @Test
    void addMarksSuccessfully() {
        MarksRequestDTO request = new MarksRequestDTO();
        request.setStudentId(4L);
        request.setSubject("Java");
        request.setExamType("Internal 1");
        request.setMarksObtained(85.0);
        request.setMaximumMarks(100.0);

        when(studentRepository.findById(4L))
                .thenReturn(Optional.of(student));

        when(marksRepository
                .existsByStudent_IdAndSubjectIgnoreCaseAndExamTypeIgnoreCase(
                        4L, "Java", "Internal 1"))
                .thenReturn(false);

        when(marksRepository.save(any(Marks.class)))
                .thenAnswer(invocation -> {
                    Marks marks = invocation.getArgument(0);
                    marks.setId(1L);
                    return marks;
                });

        MarksResponseDTO response = marksService.addMarks(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Test Student", response.getStudentName());
        assertEquals(85.0, response.getPercentage());
        assertEquals("A", response.getGrade());
        assertEquals("Java", response.getSubject());

        verify(marksRepository, times(1)).save(any(Marks.class));
    }

    @Test
    void shouldRejectMarksGreaterThanMaximum() {
        MarksRequestDTO request = new MarksRequestDTO();
        request.setStudentId(4L);
        request.setSubject("Java");
        request.setExamType("Internal 1");
        request.setMarksObtained(120.0);
        request.setMaximumMarks(100.0);

        when(studentRepository.findById(4L))
                .thenReturn(Optional.of(student));

        assertThrows(
                org.springframework.web.server.ResponseStatusException.class,
                () -> marksService.addMarks(request)
        );

        verify(marksRepository, never()).save(any(Marks.class));
    }

    @Test
    void shouldRejectDuplicateMarks() {
        MarksRequestDTO request = new MarksRequestDTO();
        request.setStudentId(4L);
        request.setSubject("Java");
        request.setExamType("Internal 1");
        request.setMarksObtained(85.0);
        request.setMaximumMarks(100.0);

        when(studentRepository.findById(4L))
                .thenReturn(Optional.of(student));

        when(marksRepository
                .existsByStudent_IdAndSubjectIgnoreCaseAndExamTypeIgnoreCase(
                        4L, "Java", "Internal 1"))
                .thenReturn(true);

        assertThrows(
                org.springframework.web.server.ResponseStatusException.class,
                () -> marksService.addMarks(request)
        );

        verify(marksRepository, never()).save(any(Marks.class));
    }

    @Test
    void shouldReturnNotFoundWhenStudentDoesNotExist() {
        MarksRequestDTO request = new MarksRequestDTO();
        request.setStudentId(999L);
        request.setSubject("Java");
        request.setExamType("Internal 1");
        request.setMarksObtained(85.0);
        request.setMaximumMarks(100.0);

        when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                org.springframework.web.server.ResponseStatusException.class,
                () -> marksService.addMarks(request)
        );

        verify(marksRepository, never()).save(any(Marks.class));
    }
}
