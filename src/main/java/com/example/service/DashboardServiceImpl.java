package com.example.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.enums.AssetStatus;
import com.example.enums.LeaveStatus;
import com.example.repository.AssetRepository;
import com.example.repository.EmployeeRepository;
import com.example.repository.LeaveRepository;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final EmployeeRepository employeeRepository;
    private final LeaveRepository leaveRepository;
    private final AssetRepository assetRepository;

    public DashboardServiceImpl(EmployeeRepository employeeRepository,
                                LeaveRepository leaveRepository,
                                AssetRepository assetRepository) {

        this.employeeRepository = employeeRepository;
        this.leaveRepository = leaveRepository;
        this.assetRepository = assetRepository;
    }

    @Override
    public Map<String, Long> getDashboardData() {

        Map<String, Long> dashboard = new HashMap<>();

        dashboard.put("employees",
                employeeRepository.count());

        dashboard.put("pendingLeaves",
                leaveRepository.countByStatus(LeaveStatus.PENDING));

        dashboard.put("approvedLeaves",
                leaveRepository.countByStatus(LeaveStatus.APPROVED));

        dashboard.put("pendingAssets",
                assetRepository.countByStatus(AssetStatus.PENDING));

        dashboard.put("deliveredAssets",
                assetRepository.countByStatus(AssetStatus.DELIVERED));

        return dashboard;

    }

}