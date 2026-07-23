package com.example.emp.service;

import com.example.emp.dto.request.EmployeeRequestDTO;
import com.example.emp.dto.response.EmployeeResponseDTO;

public interface EmployeeService {
    EmployeeResponseDTO saveEmployee(EmployeeRequestDTO request);
}
