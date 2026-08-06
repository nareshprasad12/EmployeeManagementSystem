package com.example.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.entity.AssetRequest;
import com.example.enums.AssetStatus;
import com.example.repository.AssetRepository;

@Service
public class AssetServiceImpl implements AssetService {

    private final AssetRepository assetRepository;

    public AssetServiceImpl(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    @Override
    public AssetRequest requestAsset(AssetRequest assetRequest) {

        assetRequest.setRequestDate(LocalDate.now());

        assetRequest.setStatus(AssetStatus.PENDING);

        return assetRepository.save(assetRequest);

    }

    @Override
    public List<AssetRequest> getEmployeeAssets(Integer employeeId) {

        return assetRepository.findByEmployeeId(employeeId);
    }

    @Override
    public List<AssetRequest> getAllAssets() {

        return assetRepository.findAll();
    }

    @Override
    public void approveAsset(Integer id) {

        AssetRequest asset =
                assetRepository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Asset Request Not Found"));

        asset.setStatus(AssetStatus.APPROVED);

        assetRepository.save(asset);

    }

    @Override
    public void rejectAsset(Integer id) {

        AssetRequest asset =
                assetRepository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Asset Request Not Found"));

        asset.setStatus(AssetStatus.REJECTED);

        assetRepository.save(asset);

    }

    @Override
    public void deliverAsset(Integer id) {

        AssetRequest asset =
                assetRepository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Asset Request Not Found"));

        asset.setStatus(AssetStatus.DELIVERED);

        assetRepository.save(asset);

    }
    
    @Override
    public Optional<AssetRequest> getAssetById(Integer id) {

        return assetRepository.findById(id);

    }

    @Override
    public AssetRequest updateAsset(AssetRequest assetRequest) {

        AssetRequest existing = assetRepository.findById(assetRequest.getId())
                .orElseThrow(() ->
                new RuntimeException("Asset Request Not Found"));

        if(existing.getStatus() != AssetStatus.PENDING) {

            throw new RuntimeException(
                    "Only Pending Asset Requests can be edited.");

        }

        existing.setAssetName(assetRequest.getAssetName());
        existing.setAssetType(assetRequest.getAssetType());
        existing.setQuantity(assetRequest.getQuantity());

        return assetRepository.save(existing);

    }

    // ===============================
    // Delete Asset
    // ===============================

    @Override
    public void deleteAsset(Integer id) {

        AssetRequest asset = assetRepository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Asset Request Not Found"));

        if(asset.getStatus() != AssetStatus.PENDING) {

            throw new RuntimeException(
                    "Only Pending Asset Requests can be deleted.");

        }

        assetRepository.delete(asset);

    }

}