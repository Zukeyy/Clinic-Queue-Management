package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.QueueEntryRequest;
import com.example.demo.model.Doctor;
import com.example.demo.model.QueueEntry;
import com.example.demo.repository.DoctorRepository;
import com.example.demo.repository.QueueEntryRepository;
import com.example.demo.repository.ServiceRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class QueueEntryServiceImpl implements QueueEntryService {

    @Autowired
    private QueueEntryRepository queueEntryRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public QueueEntry createQueueEntryFromRequest(QueueEntryRequest request) {
        QueueEntry entry = new QueueEntry();
        entry.setPatientName(request.getPatientName());
        entry.setPatientPhone(request.getPatientPhone());
        entry.setReasonForVisit(request.getReasonForVisit());
        entry.setStatus(request.getStatus() != null ? request.getStatus() : QueueEntry.Status.WAITING);

        // Set Service
        com.example.demo.model.Service service = serviceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new EntityNotFoundException("Service not found"));
        entry.setService(service);

        // Set Doctor if provided
        if (request.getAssignedDoctorId() != null) {
            Doctor doctor = doctorRepository.findById(request.getAssignedDoctorId())
                    .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));
            entry.setAssignedDoctor(doctor);
        } else {
            entry.setAssignedDoctor(null);
        }

        return queueEntryRepository.save(entry);
    }

    @Override
    public QueueEntry getQueueEntryById(Long id) {
        return queueEntryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("QueueEntry not found with id: " + id));
    }

    @Override
    public List<QueueEntry> getAllQueueEntries() {
        return queueEntryRepository.findAll();
    }

    @Override
    public QueueEntry updateQueueEntry(Long id, QueueEntry updatedEntry) {
        QueueEntry existingEntry = queueEntryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("QueueEntry not found with id: " + id));

        existingEntry.setPatientName(updatedEntry.getPatientName());
        existingEntry.setPatientPhone(updatedEntry.getPatientPhone());
        existingEntry.setReasonForVisit(updatedEntry.getReasonForVisit());
        if (updatedEntry.getStatus() != null) {
            existingEntry.setStatus(updatedEntry.getStatus());
        }
        existingEntry.setService(updatedEntry.getService());
        existingEntry.setAssignedDoctor(updatedEntry.getAssignedDoctor());
        existingEntry.setCheckedInAt(updatedEntry.getCheckedInAt());

        return queueEntryRepository.save(existingEntry);
    }

    @Override
    public void deleteQueueEntry(Long id) {
        if (!queueEntryRepository.existsById(id)) {
            throw new EntityNotFoundException("QueueEntry not found with id: " + id);
        }
        queueEntryRepository.deleteById(id);
    }
}
