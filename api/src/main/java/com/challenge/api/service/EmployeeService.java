package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.service.dto.CreateEmployeeRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService {

    private final Map<UUID, Employee> store = new ConcurrentHashMap<>();

    public EmployeeService() {
        Employee e1 = EmployeeFactory.seed("Ada", "Lovelace", "ada.lovelace@company.com");
        Employee e2 = EmployeeFactory.seed("Alan", "Turing", "alan.turing@company.com");
        store.put(e1.getUuid(), e1);
        store.put(e2.getUuid(), e2);
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(store.values());
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        Employee employee = store.get(uuid);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found for uuid=" + uuid);
        }
        return employee;
    }

    public Employee createEmployee(CreateEmployeeRequest req) {
        validate(req);
        Employee created = EmployeeFactory.from(req);
        store.put(created.getUuid(), created);
        return created;
    }

    private void validate(CreateEmployeeRequest req) {
        if (req == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body is required");
        }
        if (isBlank(req.getFirstName()) || isBlank(req.getLastName()) || isBlank(req.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "firstName, lastName, and email are required");
        }
        if (!req.getEmail().contains("@")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "email must be valid");
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
