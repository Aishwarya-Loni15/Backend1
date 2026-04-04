package com.example.studentportal.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.studentportal.model.Application;

public interface ApplicationRepository extends MongoRepository<Application, String> {
}
