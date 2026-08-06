package com.example.service;

import java.util.List;
import java.util.Optional;

import com.example.entity.AssetRequest;

public interface AssetService {

    AssetRequest requestAsset(AssetRequest assetRequest);

    List<AssetRequest> getEmployeeAssets(Integer employeeId);

    List<AssetRequest> getAllAssets();

    void approveAsset(Integer id);

    void rejectAsset(Integer id);

    void deliverAsset(Integer id);

    Optional<AssetRequest> getAssetById(Integer id);

    AssetRequest updateAsset(AssetRequest assetRequest);

    void deleteAsset(Integer id);
}