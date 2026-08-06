package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.AssetRequest;
import com.example.enums.AssetStatus;

public interface AssetRepository extends JpaRepository<AssetRequest, Integer> {

    List<AssetRequest> findByEmployeeId(Integer employeeId);

    List<AssetRequest> findByStatus(AssetStatus status);

    List<AssetRequest> findByAssetType(String assetType);
   
    long countByStatus(AssetStatus status);
}