package com.example.demo.service;

import com.example.demo.model.Employee;
import com.example.demo.model.LeaveRequest;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.LeaveRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveRequestService {

    @Autowired
    private LeaveRequestRepository repo;

    @Autowired
    private EmployeeRepository empRepo;

    public LeaveRequest applyLeave(Long empId, LeaveRequest leave){

        Employee emp = empRepo.findById(empId).orElseThrow(() -> new RuntimeException("Employee Not Found"));

        List<LeaveRequest> overlaps = repo.checkOverlap(empId,leave.getStartDate(),leave.getEndDate());

        if(!overlaps.isEmpty()){
            throw new RuntimeException("Overlaping approve leave exist");

        }
        leave.setEmployee(emp);
        return repo.save(leave);

    }
    public List<LeaveRequest> getAll(){
        return repo.findAll();
    }

}
