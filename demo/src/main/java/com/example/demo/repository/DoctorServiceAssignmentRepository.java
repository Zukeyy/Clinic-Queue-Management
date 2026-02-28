package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.DoctorServiceAssignment;

@Repository
public interface DoctorServiceAssignmentRepository extends JpaRepository<DoctorServiceAssignment, Long> {
    List<DoctorServiceAssignment> findByDoctorId(Long doctorId);
    List<DoctorServiceAssignment> findByServiceId(Long serviceId);
}
