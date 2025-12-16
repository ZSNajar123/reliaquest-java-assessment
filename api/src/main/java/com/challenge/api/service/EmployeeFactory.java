package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeModel;
import com.challenge.api.service.dto.CreateEmployeeRequest;
import java.time.Instant;
import java.util.UUID;

final class EmployeeFactory {

    private EmployeeFactory() {}

    static Employee seed(String firstName, String lastName, String email) {
        EmployeeModel e = new EmployeeModel();
        e.setUuid(UUID.randomUUID());
        e.setFirstName(firstName);
        e.setLastName(lastName);
        e.setEmail(email);
        e.setJobTitle("Software Engineer");
        e.setAge(22);
        e.setSalary(70000);
        e.setContractHireDate(Instant.now());
        return e;
    }

    static Employee from(CreateEmployeeRequest req) {
        EmployeeModel e = new EmployeeModel();
        e.setUuid(UUID.randomUUID());
        e.setFirstName(req.getFirstName());
        e.setLastName(req.getLastName());
        e.setEmail(req.getEmail());
        e.setJobTitle(req.getJobTitle());
        e.setAge(req.getAge());
        e.setSalary(req.getSalary());
        e.setContractHireDate(Instant.now());
        return e;
    }
}
