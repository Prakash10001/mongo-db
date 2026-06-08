package com.mongo.DB.dto;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.mongo.DB.model.Employee;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {

}
