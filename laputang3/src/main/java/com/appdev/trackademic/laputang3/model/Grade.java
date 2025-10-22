package com.appdev.trackademic.laputang3.model;

import jakarta.persistence.*;

@Entity
@Table(name = "grades")
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long grade_id;
    
    @ManyToOne
    @JoinColumn(name = "assignment_id", nullable = false)
    private Assignment assignment;
    
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    @Column(nullable = false)
    private Double score;
    
    // Constructors
    public Grade() {}
    
    public Grade(Assignment assignment, Student student, Double score) {
        this.assignment = assignment;
        this.student = student;
        this.score = score;
    }
    
    // Getters and Setters
    public Long getGradeId() { return grade_id; }
    public void setGradeId(Long grade_id) { this.grade_id = grade_id; }
    
    public Assignment getAssignment() { return assignment; }
    public void setAssignment(Assignment assignment) { this.assignment = assignment; }
    
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
}