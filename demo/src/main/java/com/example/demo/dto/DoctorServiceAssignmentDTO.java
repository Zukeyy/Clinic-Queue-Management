package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class DoctorServiceAssignmentDTO {
    private Long id;

    // Patient
    private Long patientId;
    private String patientName;      // will come from entity field (see Step 2)
    private String reasonForVisit;

    // Doctor
    private Long doctorId;
    private String doctorName;
    private String specialization;

    // Service
    private Long serviceId;
    private String serviceName;
    private Integer durationMinutes;

    // Meta
    private String createdAt;        // ISO string
}
