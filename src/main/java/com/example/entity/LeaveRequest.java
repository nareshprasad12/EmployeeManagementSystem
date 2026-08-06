package com.example.entity;

import java.time.LocalDate;

import com.example.enums.LeaveStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="leave_request")
@Getter
@Setter
@NoArgsConstructor
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message="From Date is required")
    private LocalDate fromDate;

    @NotNull(message="To Date is required")
    private LocalDate toDate;

    @NotBlank(message = "Reason is required")
    @Size(min = 10, message = "Reason must contain at least 10 characters")
    private String reason;

    private Integer totalDays;

    @Enumerated(EnumType.STRING)
    private LeaveStatus status;

    @ManyToOne
    @JoinColumn(name="employee_id")
    private Employee employee;

}