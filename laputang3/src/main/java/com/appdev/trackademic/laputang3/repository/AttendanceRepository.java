package com.appdev.trackademic.laputang3.repository;


import com.appdev.trackademic.laputang3.model.AttendanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<AttendanceRecord, Long> {
    List<AttendanceRecord> findByClassEntityClassId(Long classId);
    List<AttendanceRecord> findByStudentStudentId(Long studentId);
    Optional<AttendanceRecord> findByClassEntityClassIdAndStudentStudentIdAndDate(Long classId, Long studentId, LocalDate date);
    List<AttendanceRecord> findByClassEntityClassIdAndDate(Long classId, LocalDate date);
}