package com.example.service;

import java.util.List;
import java.util.Optional;

import com.example.entity.LeaveRequest;

public interface LeaveService {

    LeaveRequest applyLeave(LeaveRequest leaveRequest);

    List<LeaveRequest> getEmployeeLeaves(Integer employeeId);

    List<LeaveRequest> getAllLeaves();

    void approveLeave(Integer id);

    void rejectLeave(Integer id);

    Optional<LeaveRequest> getLeaveById(Integer id);

    LeaveRequest updateLeave(LeaveRequest leaveRequest);

    void deleteLeave(Integer id);

}