package com.example.demo.service;


import java.util.List;

import com.example.demo.model.Service;

public interface ServiceService {
    Service createService(Service service);
    Service getServiceById(Long id);
    List<Service> getAllServices();
    Service updateService(Long id, Service updatedService);
    void deleteService(Long id);
}
