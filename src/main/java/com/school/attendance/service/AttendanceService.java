package com.school.attendance.service;

import com.school.attendance.model.Attendance;
import com.school.attendance.model.AttendanceStatus;
import com.school.attendance.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public List<Attendance> getAttendanceByStudentId(Long studentId) {
        return attendanceRepository.findByStudentId(studentId);
    }

    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByDate(date);
    }

    public List<Attendance> getAttendanceByClassNameAndDate(String className, LocalDate date) {
        return attendanceRepository.findByClassNameAndDate(className, date);
    }

    public Attendance markAttendance(Attendance attendance) {
        // Check if attendance already exists for this student and date
        attendanceRepository.findByStudentIdAndDate(
                attendance.getStudent().getId(), attendance.getDate()
        ).ifPresent(existingAttendance -> {
            throw new RuntimeException("Attendance already marked for this student on " + attendance.getDate());
        });

        return attendanceRepository.save(attendance);
    }

    public Attendance updateAttendance(Long id, AttendanceStatus status) {
        return attendanceRepository.findById(id).map(attendance -> {
            attendance.setStatus(status);
            return attendanceRepository.save(attendance);
        }).orElseThrow(() -> new RuntimeException("Attendance record not found with id: " + id));
    }

    public void deleteAttendance(Long id) {
        attendanceRepository.deleteById(id);
    }
}