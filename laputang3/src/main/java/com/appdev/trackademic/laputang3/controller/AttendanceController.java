package com.appdev.trackademic.laputang3.controller;

import com.appdev.trackademic.laputang3.model.AttendanceRecord;
import com.appdev.trackademic.laputang3.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    
    @Autowired
    private AttendanceService attendanceService;
    
    @GetMapping
    public List<AttendanceRecord> getAllAttendanceRecords() {
        return attendanceService.getAllAttendanceRecords();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<AttendanceRecord> getAttendanceRecordById(@PathVariable Long id) {
        Optional<AttendanceRecord> record = attendanceService.getAttendanceRecordById(id);
        return record.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/class/{classId}")
    public List<AttendanceRecord> getAttendanceByClassId(@PathVariable Long classId) {
        return attendanceService.getAttendanceByClassId(classId);
    }
    
    @GetMapping("/student/{studentId}")
    public List<AttendanceRecord> getAttendanceByStudentId(@PathVariable Long studentId) {
        return attendanceService.getAttendanceByStudentId(studentId);
    }
    
    @GetMapping("/class/{classId}/date/{date}")
    public List<AttendanceRecord> getAttendanceByClassAndDate(
            @PathVariable Long classId, 
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return attendanceService.getAttendanceByClassAndDate(classId, date);
    }
    
    @PostMapping
    public AttendanceRecord createAttendanceRecord(@RequestBody AttendanceRecord attendanceRecord) {
        return attendanceService.saveAttendanceRecord(attendanceRecord);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<AttendanceRecord> updateAttendanceRecord(
            @PathVariable Long id, 
            @RequestBody AttendanceRecord recordDetails) {
        Optional<AttendanceRecord> record = attendanceService.getAttendanceRecordById(id);
        if (record.isPresent()) {
            AttendanceRecord existingRecord = record.get();
            existingRecord.setStatus(recordDetails.getStatus());
            existingRecord.setDate(recordDetails.getDate());
            return ResponseEntity.ok(attendanceService.saveAttendanceRecord(existingRecord));
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendanceRecord(@PathVariable Long id) {
        if (attendanceService.getAttendanceRecordById(id).isPresent()) {
            attendanceService.deleteAttendanceRecord(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}