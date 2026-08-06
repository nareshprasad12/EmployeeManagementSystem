package com.example.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.LeaveRequest;
import com.example.enums.LeaveStatus;

public interface LeaveRepository extends JpaRepository<LeaveRequest, Integer> {

    List<LeaveRequest> findByEmployeeId(Integer employeeId);

    List<LeaveRequest> findByStatus(LeaveStatus status);

    List<LeaveRequest> findByFromDateBetween(LocalDate fromDate,
                                              LocalDate toDate);
    long countByStatus(LeaveStatus status);
}