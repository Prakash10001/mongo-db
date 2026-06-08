package com.mongo.DB.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mongo.DB.dto.EmployeeRepository;
import com.mongo.DB.model.Employee;

@RestController
public class EmployeeController {
	
	@Autowired
    private EmployeeRepository emprepo;

    public EmployeeController(EmployeeRepository emprepo) {
		super();
		this.emprepo = emprepo;
	}

	@Value("${spring.data.mongodb.uri:NOT_FOUND}")
    private String uri;

    @GetMapping("/mongo-uri")
    public String getUri() {
        return uri;
    }

    @PostMapping("/")
    public Employee saveEmployee(@RequestBody Employee emp) {
        return emprepo.save(emp);
    }
}
