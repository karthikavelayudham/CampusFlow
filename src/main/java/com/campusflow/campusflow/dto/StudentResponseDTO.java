
package com.campusflow.campusflow.dto;

public class StudentResponseDTO {

    private Long id;
    private String studentId;
    private String name;
    private String email;
    private Integer age;
    private String department;
    private String phoneNumber;

    public StudentResponseDTO() {
    }

    public StudentResponseDTO(
            Long id,
            String studentId,
            String name,
            String email,
            Integer age,
            String department,
            String phoneNumber) {

        this.id = id;
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.age = age;
        this.department = department;
        this.phoneNumber = phoneNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
