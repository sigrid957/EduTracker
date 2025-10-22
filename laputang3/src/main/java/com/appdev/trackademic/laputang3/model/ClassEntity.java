package com.appdev.trackademic.laputang3.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "classes")
public class ClassEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long class_id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false, unique = true)
    private String code;
    
    @ManyToOne
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;
    
    @OneToMany(mappedBy = "classEntity", cascade = CascadeType.ALL)
    private List<Enrollment> enrollments;
    
    @OneToMany(mappedBy = "classEntity", cascade = CascadeType.ALL)
    private List<Assignment> assignments;
    
    @OneToMany(mappedBy = "classEntity", cascade = CascadeType.ALL)
    private List<AttendanceRecord> attendanceRecords;
    
    // Constructors
    public ClassEntity() {}
    
    public ClassEntity(String title, String code, Teacher teacher) {
        this.title = title;
        this.code = code;
        this.teacher = teacher;
    }
    
    // Getters and Setters
    public Long getClassId() { return class_id; }
    public void setClassid(Long class_id) { this.class_id = class_id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
    
    public List<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
    
    public List<Assignment> getAssignments() { return assignments; }
    public void setAssignments(List<Assignment> assignments) { this.assignments = assignments; }
    
    public List<AttendanceRecord> getAttendanceRecords() { return attendanceRecords; }
    public void setAttendanceRecords(List<AttendanceRecord> attendanceRecords) { this.attendanceRecords = attendanceRecords; }
}