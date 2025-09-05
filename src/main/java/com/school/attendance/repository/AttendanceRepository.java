package com.school.attendance.repository;

import com.school.attendance.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    Optional<Attendance> findByStudentIdAndDate(Long studentId, LocalDate date);
    List<Attendance> findByStudentId(Long studentId);
    List<Attendance> findByDate(LocalDate date);

    @Query("SELECT a FROM Attendance a WHERE a.student.className = :className AND a.date = :date")
    List<Attendance> findByClassNameAndDate(@Param("className") String className, @Param("date") LocalDate date);

    List<Attendance> findByMarkedById(Long teacherId);
}