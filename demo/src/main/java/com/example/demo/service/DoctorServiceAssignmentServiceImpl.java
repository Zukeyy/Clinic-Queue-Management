package com.example.demo.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.DoctorServiceAssignment;
import com.example.demo.repository.DoctorServiceAssignmentRepository;

@Service
public class DoctorServiceAssignmentServiceImpl implements DoctorServiceAssignmentService {

    @Autowired
    private DoctorServiceAssignmentRepository assignmentRepository;

    @Override
    public DoctorServiceAssignment createAssignment(DoctorServiceAssignment assignment) {
        return assignmentRepository.save(assignment);
    }

    @Override
    public List<DoctorServiceAssignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    @Override
    public Optional<DoctorServiceAssignment> getAssignmentById(Long id) {
        return assignmentRepository.findById(id);
    }

    @Override
    public DoctorServiceAssignment updateAssignment(Long id, DoctorServiceAssignment updatedAssignment) {
        DoctorServiceAssignment existing = assignmentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Assignment not found"));
        existing.setDoctor(updatedAssignment.getDoctor());
        existing.setService(updatedAssignment.getService());
        return assignmentRepository.save(existing);
    }

    @Override
    public void deleteAssignment(Long id) {
        assignmentRepository.deleteById(id);
    }

    @Override
    public List<DoctorServiceAssignment> getAssignmentsByDoctorId(Long doctorId) {
        return assignmentRepository.findByDoctorId(doctorId);
    }

    @Override
    public List<DoctorServiceAssignment> getAssignmentsByServiceId(Long serviceId) {
        return assignmentRepository.findByServiceId(serviceId);
    }
}
