package com.appdev.trackademic.laputang3.repository;

import com.appdev.trackademic.laputang3.model.ClassEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ClassRepository extends JpaRepository<ClassEntity, Long> {
    Optional<ClassEntity> findByCode(String code);
    List<ClassEntity> findByTeacherTeacherId(Long teacherId);
    boolean existsByCode(String code);
}