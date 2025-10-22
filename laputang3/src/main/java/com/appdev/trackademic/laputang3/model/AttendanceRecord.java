package com.appdev.trackademic.laputang3.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "attendance_records")
public class AttendanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendance_id;
    
    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private ClassEntity classEntity;
    
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    @Column(nullable = false)
    private LocalDate date;
    
    @Column(nullable = false)
    private String status; // Present, Absent, Late
    
    // Constructors
    public AttendanceRecord() {}
    
    public AttendanceRecord(ClassEntity classEntity, Student student, LocalDate date, String status) {
        this.classEntity = classEntity;
        this.student = student;
        this.date = date;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getAttendanceId() { return attendance_id; }
    public void setAttendanceId(Long attendance_id) { this.attendance_id = attendance_id; }
    
    public ClassEntity getClassEntity() { return classEntity; }
    public void setClassEntity(ClassEntity classEntity) { this.classEntity = classEntity; }
    
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}