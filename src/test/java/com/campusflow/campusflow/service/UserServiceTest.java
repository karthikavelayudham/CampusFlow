
package com.campusflow.campusflow.service;

import com.campusflow.campusflow.entity.Role;
import com.campusflow.campusflow.entity.User;
import com.campusflow.campusflow.repository.UserRepository;
import com.campusflow.campusflow.security.JwtService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User(
                "testuser",
                "test@gmail.com",
                "encodedPassword",
                Role.STUDENT
        );
    }

    @Test
    void registerUserSuccessfully() {

        when(userRepository.existsByUsername("testuser"))
                .thenReturn(false);

        when(userRepository.existsByEmail("test@gmail.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenReturn(user);

        User response = userService.registerUser(
                "testuser",
                "test@gmail.com",
                "password123"
        );

        assertNotNull(response);
        assertEquals("testuser", response.getUsername());
        assertEquals("encodedPassword", response.getPassword());
        assertEquals(Role.STUDENT, response.getRole());

        verify(passwordEncoder).encode("password123");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void shouldRejectDuplicateUsername() {

        when(userRepository.existsByUsername("testuser"))
                .thenReturn(true);

        assertThrows(
                ResponseStatusException.class,
                () -> userService.registerUser(
                        "testuser",
                        "test@gmail.com",
                        "password123"
                )
        );

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldRejectDuplicateEmail() {

        when(userRepository.existsByUsername("testuser"))
                .thenReturn(false);

        when(userRepository.existsByEmail("test@gmail.com"))
                .thenReturn(true);

        assertThrows(
                ResponseStatusException.class,
                () -> userService.registerUser(
                        "testuser",
                        "test@gmail.com",
                        "password123"
                )
        );

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void loginUserSuccessfully() {

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                "password123",
                "encodedPassword"
        )).thenReturn(true);

        when(jwtService.generateToken("testuser", "STUDENT"))
                .thenReturn("test-jwt-token");

        String token = userService.loginUser(
                "testuser",
                "password123"
        );

        assertNotNull(token);
        assertEquals("test-jwt-token", token);

        verify(jwtService).generateToken("testuser", "STUDENT");
    }

    @Test
    void shouldRejectInvalidPassword() {

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                "wrongPassword",
                "encodedPassword"
        )).thenReturn(false);

        assertThrows(
                ResponseStatusException.class,
                () -> userService.loginUser(
                        "testuser",
                        "wrongPassword"
                )
        );

        verify(jwtService, never())
                .generateToken(anyString(), anyString());
    }
}
