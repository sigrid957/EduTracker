package com.appdev.trackademic.laputang3.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "assignments")
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long assignment_id;
    
    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private ClassEntity classEntity;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private LocalDate due_date;
    
    @OneToMany(mappedBy = "assignment", cascade = CascadeType.ALL)
    private List<Grade> grades;
    
    // Constructors
    public Assignment() {}
    
    public Assignment(ClassEntity classEntity, String title, LocalDate due_date) {
        this.classEntity = classEntity;
        this.title = title;
        this.due_date = due_date;
    }
    
    // Getters and Setters
    public Long getAssignmentId() { return assignment_id; }
    public void setAssignmentId(Long assignment_id) { this.assignment_id = assignment_id; }
    
    public ClassEntity getClassEntity() { return classEntity; }
    public void setClassEntity(ClassEntity classEntity) { this.classEntity = classEntity; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public LocalDate getDueDate() { return due_date; }
    public void setDueDate(LocalDate due_date) { this.due_date = due_date; }
    
    public List<Grade> getGrades() { return grades; }
    public void setGrades(List<Grade> grades) { this.grades = grades; }
}