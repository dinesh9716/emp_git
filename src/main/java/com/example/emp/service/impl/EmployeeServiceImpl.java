package com.example.emp.service.impl;

import com.example.emp.dto.request.EmployeeRequestDTO;
import com.example.emp.dto.response.EmployeeResponseDTO;
import com.example.emp.entity.Employee;
import com.example.emp.repository.EmployeeRepository;
import com.example.emp.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO request) {

        Employee employee = Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .salary(request.getSalary())
                .build();

        Employee savedEmployee = employeeRepository.save(employee);

        return EmployeeResponseDTO.builder()
                .id(savedEmployee.getId())
                .firstName(savedEmployee.getFirstName())
                .lastName(savedEmployee.getLastName())
                .email(savedEmployee.getEmail())
                .salary(savedEmployee.getSalary())
                .build();
    }
}