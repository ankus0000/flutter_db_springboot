package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="leave_requests")
@Getter
@Setter
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name= "employee_id")
    private Employee employee;

    private LocalDate startDate;
    private LocalDate endDate;

    private String leaveType;
    private String reason;

    private String status= "Pending";
    private LocalDateTime createdAt = LocalDateTime.now();



}
