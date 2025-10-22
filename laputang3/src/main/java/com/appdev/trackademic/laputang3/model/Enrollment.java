package com.appdev.trackademic.laputang3.model;

import jakarta.persistence.*;

@Entity
@Table(name = "class_student")
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private ClassEntity classEntity;
    
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    // Constructors
    public Enrollment() {}
    
    public Enrollment(ClassEntity classEntity, Student student) {
        this.classEntity = classEntity;
        this.student = student;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public ClassEntity getClassEntity() { return classEntity; }
    public void setClassEntity(ClassEntity classEntity) { this.classEntity = classEntity; }
    
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
}