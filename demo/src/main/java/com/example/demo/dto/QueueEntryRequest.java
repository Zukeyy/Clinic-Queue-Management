package com.example.demo.dto;


import com.example.demo.model.QueueEntry.Status;

import lombok.Data;

@Data
public class QueueEntryRequest {
    private String patientName;
    private String patientPhone;
    private String reasonForVisit;
    private Status status;
    private Long serviceId;
    private Long assignedDoctorId; // optional
}
