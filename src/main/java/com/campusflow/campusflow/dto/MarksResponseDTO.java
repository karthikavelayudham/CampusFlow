
package com.campusflow.campusflow.dto;

public class MarksResponseDTO {

    private Long id;
    private Long studentId;
    private String studentName;
    private String subject;
    private String examType;
    private Double marksObtained;
    private Double maximumMarks;
    private Double percentage;
    private String grade;

    public MarksResponseDTO(
            Long id,
            Long studentId,
            String studentName,
            String subject,
            String examType,
            Double marksObtained,
            Double maximumMarks,
            Double percentage,
            String grade
    ) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.examType = examType;
        this.marksObtained = marksObtained;
        this.maximumMarks = maximumMarks;
        this.percentage = percentage;
        this.grade = grade;
    }

    public Long getId() { return id; }
    public Long getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getSubject() { return subject; }
    public String getExamType() { return examType; }
    public Double getMarksObtained() { return marksObtained; }
    public Double getMaximumMarks() { return maximumMarks; }
    public Double getPercentage() { return percentage; }
    public String getGrade() { return grade; }
}
