package com.example.demo.repository;

import com.example.demo.model.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface LeaveRequestRepository extends JpaRepository <LeaveRequest,Long>{

    @Query("""
SELECT l FROM LeaveRequest l
WHERE l.employee.id = :empId
AND l.status = 'Approved'
AND :start <= l.endDate
AND :end >= l.startDate
""")
    List<LeaveRequest> checkOverlap(
            @Param("empId") Long empId,
            @Param("start") LocalDate start,
            @Param("end") LocalDate end
    );



}
