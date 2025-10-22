package com.appdev.trackademic.laputang3.service;

import com.appdev.trackademic.laputang3.model.AttendanceRecord;
import com.appdev.trackademic.laputang3.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {
    
    @Autowired
    private AttendanceRepository attendanceRepository;
    
    public List<AttendanceRecord> getAllAttendanceRecords() {
        return attendanceRepository.findAll();
    }
    
    public Optional<AttendanceRecord> getAttendanceRecordById(Long id) {
        return attendanceRepository.findById(id);
    }
    
    public List<AttendanceRecord> getAttendanceByClassId(Long classId) {
        return attendanceRepository.findByClassEntityClassId(classId);
    }
    
    public List<AttendanceRecord> getAttendanceByStudentId(Long studentId) {
        return attendanceRepository.findByStudentStudentId(studentId);
    }
    
    public List<AttendanceRecord> getAttendanceByClassAndDate(Long classId, LocalDate date) {
        return attendanceRepository.findByClassEntityClassIdAndDate(classId, date);
    }
    
    public Optional<AttendanceRecord> getAttendanceByClassStudentAndDate(Long classId, Long studentId, LocalDate date) {
        return attendanceRepository.findByClassEntityClassIdAndStudentStudentIdAndDate(classId, studentId, date);
    }
    
    public AttendanceRecord saveAttendanceRecord(AttendanceRecord attendanceRecord) {
        return attendanceRepository.save(attendanceRecord);
    }
    
    public void deleteAttendanceRecord(Long id) {
        attendanceRepository.deleteById(id);
    }
}
