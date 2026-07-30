package com.example.emp.mapper;


import com.example.emp.dto.request.EmployeeRequestDTO;
import com.example.emp.dto.response.EmpNoSalDTO;
import com.example.emp.dto.response.EmployeeResponseDTO;
import com.example.emp.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequestDTO request) {

        return Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .salary(request.getSalary())
                .build();
    }

    public EmployeeResponseDTO toResponse(Employee employee) {

        return EmployeeResponseDTO.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .salary(employee.getSalary())
                .build();
    }
    public EmpNoSalDTO NoSalary(Employee employee) {
        return EmpNoSalDTO.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .build();
    }

}