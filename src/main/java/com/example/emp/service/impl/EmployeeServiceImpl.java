package com.example.emp.service.impl;

import com.example.emp.dto.request.EmployeeRequestDTO;
import com.example.emp.dto.response.EmpNoSalDTO;
import com.example.emp.dto.response.EmployeeResponseDTO;
import com.example.emp.entity.Employee;
import com.example.emp.exception.ResourceNotFoundException;
import com.example.emp.mapper.EmployeeMapper;
import com.example.emp.repository.EmployeeRepository;
import com.example.emp.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO request) {
        Employee employee=employeeMapper.toEntity(request);


        Employee savedEmployee = employeeRepository.save(employee);

        return employeeMapper.toResponse(savedEmployee);
    }
    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {
        Employee employee=employeeRepository.findById(id).orElseThrow(() ->new ResourceNotFoundException("Employee not found"));
        return employeeMapper.toResponse(employee);
    }

    @Override
    public EmpNoSalDTO getNoSalary(Long id) {
        Employee employee=employeeRepository.findById(id).orElseThrow(() ->new ResourceNotFoundException("emp not found"));
        return employeeMapper.NoSalary(employee);
    }

    @Override
    public List<EmpNoSalDTO> getAllEmployees() {
         return employeeRepository.findAll()
                 .stream()
                 .map(employeeMapper::NoSalary)
                 .toList();
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO request) {
        Employee employee=employeeRepository.findById(id).orElseThrow(()->new RuntimeException("emp not found"));
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        Employee updatedEmp=employeeRepository.save(employee);
        return employeeMapper.toResponse(updatedEmp);
    }

    @Override
    public void deleteEmp(Long id) {
        Employee employee=employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("emp not found"));
        employeeRepository.delete(employee);
    }

}