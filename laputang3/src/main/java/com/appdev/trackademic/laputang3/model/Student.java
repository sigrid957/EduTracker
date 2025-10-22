package com.appdev.trackademic.laputang3.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long student_id;
    
    @Column(nullable = false, unique = true)
    private String student_number;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Enrollment> enrollments;
    
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Grade> grades;
    
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<AttendanceRecord> attendanceRecords;
    
    // Constructors
    public Student() {}
    
    public Student(String student_number, String name, String email) {
        this.student_number = student_number;
        this.name = name;
        this.email = email;
    }
    
    // Getters and Setters
    public Long getStudentId() { return student_id; }
    public void setStudentId(Long student_id) { this.student_id = student_id; }
    
    public String getStudentNumber() { return student_number; }
    public void setStudentNumber(String student_number) { this.student_number = student_number; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public List<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
    
    public List<Grade> getGrades() { return grades; }
    public void setGrades(List<Grade> grades) { this.grades = grades; }
    
    public List<AttendanceRecord> getAttendanceRecords() { return attendanceRecords; }
    public void setAttendanceRecords(List<AttendanceRecord> attendanceRecords) { this.attendanceRecords = attendanceRecords; }
}