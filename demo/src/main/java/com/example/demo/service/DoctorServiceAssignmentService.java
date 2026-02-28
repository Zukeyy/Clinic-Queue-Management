package com.example.demo.service;


import java.util.List;
import java.util.Optional;

import com.example.demo.model.DoctorServiceAssignment;

public interface DoctorServiceAssignmentService {
    DoctorServiceAssignment createAssignment(DoctorServiceAssignment assignment);
    List<DoctorServiceAssignment> getAllAssignments();
    Optional<DoctorServiceAssignment> getAssignmentById(Long id);
    DoctorServiceAssignment updateAssignment(Long id, DoctorServiceAssignment updatedAssignment);
    void deleteAssignment(Long id);
    
    // helper methods for frontend/queue
    List<DoctorServiceAssignment> getAssignmentsByDoctorId(Long doctorId);
    List<DoctorServiceAssignment> getAssignmentsByServiceId(Long serviceId);
}
