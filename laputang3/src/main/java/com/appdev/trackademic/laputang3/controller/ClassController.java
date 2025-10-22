package com.appdev.trackademic.laputang3.controller;


import com.appdev.trackademic.laputang3.model.ClassEntity;
import com.appdev.trackademic.laputang3.service.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/classes")
public class ClassController {
    
    @Autowired
    private ClassService classService;
    
    @GetMapping
    public List<ClassEntity> getAllClasses() {
        return classService.getAllClasses();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ClassEntity> getClassById(@PathVariable Long id) {
        Optional<ClassEntity> classEntity = classService.getClassById(id);
        return classEntity.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/teacher/{teacherId}")
    public List<ClassEntity> getClassesByTeacherId(@PathVariable Long teacherId) {
        return classService.getClassesByTeacherId(teacherId);
    }
    
    @PostMapping
    public ClassEntity createClass(@RequestBody ClassEntity classEntity) {
        return classService.saveClass(classEntity);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ClassEntity> updateClass(@PathVariable Long id, @RequestBody ClassEntity classDetails) {
        Optional<ClassEntity> classEntity = classService.getClassById(id);
        if (classEntity.isPresent()) {
            ClassEntity existingClass = classEntity.get();
            existingClass.setTitle(classDetails.getTitle());
            existingClass.setCode(classDetails.getCode());
            existingClass.setTeacher(classDetails.getTeacher());
            return ResponseEntity.ok(classService.saveClass(existingClass));
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClass(@PathVariable Long id) {
        if (classService.getClassById(id).isPresent()) {
            classService.deleteClass(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}