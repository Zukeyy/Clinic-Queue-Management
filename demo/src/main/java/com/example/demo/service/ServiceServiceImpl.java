package com.example.demo.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.Service;
import com.example.demo.repository.ServiceRepository;

@org.springframework.stereotype.Service
public class ServiceServiceImpl implements ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    @Override
    public Service createService(Service service) {
        return serviceRepository.save(service);
    }

    @Override
    public Service getServiceById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));
    }

    @Override
    public List<Service> getAllServices() {
        return serviceRepository.findAll();
    }

    @Override
    public Service updateService(Long id, Service updatedService) {
        Service existing = getServiceById(id);
        existing.setName(updatedService.getName());
        existing.setDescription(updatedService.getDescription());
        existing.setDurationMinutes(updatedService.getDurationMinutes());
        return serviceRepository.save(existing);
    }

    @Override
    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }
}

