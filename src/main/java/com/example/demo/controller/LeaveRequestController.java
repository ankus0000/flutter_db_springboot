package com.example.demo.controller;

import com.example.demo.model.LeaveRequest;
import com.example.demo.service.LeaveRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/leaves")
public class LeaveRequestController {

    @Autowired
    private LeaveRequestService service;

    @PostMapping("/{empId}")
    public LeaveRequest apply(@PathVariable Long empId, @RequestBody LeaveRequest leave){
        return service.applyLeave(empId,leave);
    }

    @GetMapping
    public List<LeaveRequest> list(){
        return service.getAll();
    }


}
