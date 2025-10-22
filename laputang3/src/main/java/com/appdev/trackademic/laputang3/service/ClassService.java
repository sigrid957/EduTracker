package com.appdev.trackademic.laputang3.service;

import com.appdev.trackademic.laputang3.model.ClassEntity;
import com.appdev.trackademic.laputang3.repository.ClassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClassService {
    
    @Autowired
    private ClassRepository classRepository;
    
    public List<ClassEntity> getAllClasses() {
        return classRepository.findAll();
    }
    
    public Optional<ClassEntity> getClassById(Long id) {
        return classRepository.findById(id);
    }
    
    public Optional<ClassEntity> getClassByCode(String code) {
        return classRepository.findByCode(code);
    }
    
    public List<ClassEntity> getClassesByTeacherId(Long teacherId) {
        return classRepository.findByTeacherTeacherId(teacherId);
    }
    
    public ClassEntity saveClass(ClassEntity classEntity) {
        return classRepository.save(classEntity);
    }
    
    public void deleteClass(Long id) {
        classRepository.deleteById(id);
    }
    
    public boolean classCodeExists(String code) {
        return classRepository.existsByCode(code);
    }
}