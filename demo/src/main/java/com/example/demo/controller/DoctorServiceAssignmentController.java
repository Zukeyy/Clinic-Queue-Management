package com.example.demo.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.DoctorServiceAssignmentDTO;
import com.example.demo.model.DoctorServiceAssignment;
import com.example.demo.service.DoctorServiceAssignmentService;

@RestController
@RequestMapping("/api/assignments")
public class DoctorServiceAssignmentController {

    @Autowired
    private DoctorServiceAssignmentService assignmentService;

    // --- Mapper: Entity -> DTO ---
    private DoctorServiceAssignmentDTO toDTO(DoctorServiceAssignment a) {
        Long patientId = (a.getPatient() != null) ? a.getPatient().getId() : null;

        return DoctorServiceAssignmentDTO.builder()
            .id(a.getId())

            // Patient info
            .patientId(patientId)
            .patientName(a.getPatientName())
            .reasonForVisit(a.getReasonForVisit())

            // Doctor info
            .doctorId(a.getDoctor() != null ? a.getDoctor().getId() : null)
            .doctorName(a.getDoctor() != null ? a.getDoctor().getName() : null)
            .specialization(a.getDoctor() != null ? a.getDoctor().getSpecialization() : null)

            // Service info
            .serviceId(a.getService() != null ? a.getService().getId() : null)
            .serviceName(a.getService() != null ? a.getService().getName() : null)
            .durationMinutes(a.getService() != null ? a.getService().getDurationMinutes() : null)

            // Metadata
            .createdAt(a.getCreatedAt() != null ? a.getCreatedAt().toString() : null)
            .build();
    }

    // --- CRUD endpoints ---

    @PostMapping
    public ResponseEntity<DoctorServiceAssignmentDTO> create(@RequestBody DoctorServiceAssignment assignment) {
        DoctorServiceAssignment saved = assignmentService.createAssignment(assignment);
        return new ResponseEntity<>(toDTO(saved), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DoctorServiceAssignmentDTO>> getAll() {
        List<DoctorServiceAssignmentDTO> list = assignmentService.getAllAssignments()
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorServiceAssignmentDTO> getById(@PathVariable Long id) {
        DoctorServiceAssignment assignment = assignmentService.getAssignmentById(id)
            .orElseThrow(() -> new RuntimeException("Assignment not found"));
        return ResponseEntity.ok(toDTO(assignment));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorServiceAssignmentDTO> update(@PathVariable Long id,
                                                             @RequestBody DoctorServiceAssignment assignment) {
        DoctorServiceAssignment updated = assignmentService.updateAssignment(id, assignment);
        return ResponseEntity.ok(toDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }

    // --- Query endpoints ---
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<DoctorServiceAssignmentDTO>> getByDoctor(@PathVariable Long doctorId) {
        List<DoctorServiceAssignmentDTO> list = assignmentService.getAssignmentsByDoctorId(doctorId)
            .stream().map(this::toDTO).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/service/{serviceId}")
    public ResponseEntity<List<DoctorServiceAssignmentDTO>> getByService(@PathVariable Long serviceId) {
        List<DoctorServiceAssignmentDTO> list = assignmentService.getAssignmentsByServiceId(serviceId)
            .stream().map(this::toDTO).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }
}
