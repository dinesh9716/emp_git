package com.example.emp.service;

import com.example.emp.dto.request.EmployeeRequestDTO;
import com.example.emp.dto.response.EmpNoSalDTO;
import com.example.emp.dto.response.EmployeeResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EmployeeService {
    EmployeeResponseDTO saveEmployee(EmployeeRequestDTO request);

    EmployeeResponseDTO getEmployeeById(Long id);

    EmpNoSalDTO getNoSalary(Long id);

    List<EmpNoSalDTO> getAllEmployees();

    EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO request);

    void deleteEmp(Long id);

    Page<EmployeeResponseDTO> getAllEmployees(int page, int size);

}
