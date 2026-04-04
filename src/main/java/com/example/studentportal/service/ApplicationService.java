package com.example.studentportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentportal.model.Application;
import com.example.studentportal.repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository appRepository;

    // ✅ SUBMIT APPLICATION
    public Application submit(Application app) {
        return appRepository.save(app);
    }

    // ✅ GET ALL APPLICATIONS
    public List<Application> getAll() {
        return appRepository.findAll();
    }

    // ✅ UPDATE STATUS
    public Application updateStatus(String id, String status) {
        Application app = appRepository.findById(id).orElseThrow();
        app.setStatus(status);
        return appRepository.save(app);
    }

    // ✅ DELETE APPLICATION
    public void delete(String id) {
        appRepository.deleteById(id);
    }
}