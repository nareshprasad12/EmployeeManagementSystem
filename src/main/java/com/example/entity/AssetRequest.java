package com.example.entity;

import java.time.LocalDate;

import com.example.enums.AssetStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "asset_request")
@Getter
@Setter
@NoArgsConstructor
public class AssetRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Asset Name is required")
    private String assetName;

    @NotBlank(message = "Asset Type is required")
    private String assetType;

    @Positive(message = "Quantity must be greater than 0")
    private Integer quantity;

    private LocalDate requestDate;

    @Enumerated(EnumType.STRING)
    private AssetStatus status;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

}