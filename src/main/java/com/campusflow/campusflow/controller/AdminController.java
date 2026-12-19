
package com.campusflow.campusflow.controller;

import com.campusflow.campusflow.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @PutMapping("/users/{username}/password")
    public ResponseEntity<String> resetStudentPassword(
            @PathVariable String username,
            @RequestBody Map<String, String> request) {

        String newPassword = request.get("newPassword");

        if (newPassword == null || newPassword.length() < 8) {
            return ResponseEntity.badRequest()
                    .body("Password must contain at least 8 characters");
        }

        userService.resetStudentPassword(username, newPassword);

        return ResponseEntity.ok("Student password reset successfully");
    }
}
