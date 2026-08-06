package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import java.time.temporal.ChronoUnit;
import com.example.entity.LeaveRequest;
import com.example.enums.LeaveStatus;
import com.example.repository.LeaveRepository;

@Service
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRepository leaveRepository;

    public LeaveServiceImpl(LeaveRepository leaveRepository) {
        this.leaveRepository = leaveRepository;
    }

   
    @Override
    public LeaveRequest applyLeave(LeaveRequest leaveRequest) {

        if (leaveRequest.getFromDate().isAfter(
                leaveRequest.getToDate())) {

            throw new RuntimeException(
                    "From Date cannot be after To Date");
        }

        long days = ChronoUnit.DAYS.between(
                leaveRequest.getFromDate(),
                leaveRequest.getToDate()) + 1;

        if (days > 30) {

            throw new RuntimeException(
                    "Leave duration cannot exceed 30 days");
        }

        List<LeaveRequest> leaves =
                leaveRepository.findByEmployeeId(
                        leaveRequest.getEmployee().getId());

        for (LeaveRequest existingLeave : leaves) {

            if (!(leaveRequest.getToDate().isBefore(existingLeave.getFromDate())
                    || leaveRequest.getFromDate().isAfter(existingLeave.getToDate()))) {

                throw new RuntimeException(
                        "Leave dates overlap with an existing leave request");
            }

        }

        leaveRequest.setTotalDays((int) days);

        leaveRequest.setStatus(LeaveStatus.PENDING);

        return leaveRepository.save(leaveRequest);

    }
    @Override
    public List<LeaveRequest> getEmployeeLeaves(Integer employeeId) {

        return leaveRepository.findByEmployeeId(employeeId);
    }

    @Override
    public List<LeaveRequest> getAllLeaves() {

        return leaveRepository.findAll();
    }
    
    @Override
    public void approveLeave(Integer id) {

        LeaveRequest leave =
                leaveRepository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Leave Request Not Found"));

        leave.setStatus(LeaveStatus.APPROVED);

        leaveRepository.save(leave);

    }
    
    @Override
    public void rejectLeave(Integer id) {

        LeaveRequest leave =
                leaveRepository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Leave Request Not Found"));

        leave.setStatus(LeaveStatus.REJECTED);

        leaveRepository.save(leave);

    }
    
   
    @Override
    public Optional<LeaveRequest> getLeaveById(Integer id) {

        return leaveRepository.findById(id);

    }

    @Override
    public LeaveRequest updateLeave(LeaveRequest leaveRequest) {

        LeaveRequest existing = leaveRepository.findById(leaveRequest.getId())
                .orElseThrow(() -> new RuntimeException("Leave Request Not Found"));

        if(existing.getStatus()!=LeaveStatus.PENDING){

            throw new RuntimeException("Only Pending Leave can be edited.");

        }

        long days = ChronoUnit.DAYS.between(
                leaveRequest.getFromDate(),
                leaveRequest.getToDate()) + 1;

        existing.setFromDate(leaveRequest.getFromDate());
        existing.setToDate(leaveRequest.getToDate());
        existing.setReason(leaveRequest.getReason());
        existing.setTotalDays((int)days);

        return leaveRepository.save(existing);

    }

    @Override
    public void deleteLeave(Integer id) {

        LeaveRequest leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave Request Not Found"));

        if(leave.getStatus()!=LeaveStatus.PENDING){

            throw new RuntimeException("Only Pending Leave can be deleted.");

        }

        leaveRepository.delete(leave);

    }
}