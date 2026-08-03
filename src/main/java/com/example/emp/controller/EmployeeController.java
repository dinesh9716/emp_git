package com.example.emp.controller;

import com.example.emp.dto.request.EmployeeRequestDTO;
import com.example.emp.dto.response.EmpNoSalDTO;
import com.example.emp.dto.response.EmployeeResponseDTO;
import com.example.emp.payload.ApiResponse;
import com.example.emp.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

//    @PostMapping
//    public EmployeeResponseDTO saveEmployee(
//            @Valid @RequestBody EmployeeRequestDTO request) {
//
//        return employeeService.saveEmployee(request);
//    }

//    @PostMapping
//    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> saveEmployee(@Valid @PathVariable @RequestBody  EmployeeRequestDTO request) {
//        EmployeeResponseDTO responseDTO=employeeService.saveEmployee(request);
//
//        ApiResponse<EmployeeResponseDTO> response=ApiResponse.<EmployeeResponseDTO>builder()
//                .success(true)
//                .message("emp created successfully")
//                .data(responseDTO)
//                .build();
//        return ResponseEntity.status(HttpStatus.CREATED).body(response);
//    }

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> saveEmployee(
            @Valid @RequestBody EmployeeRequestDTO request) {

        EmployeeResponseDTO response =
                employeeService.saveEmployee(request);

        ApiResponse<EmployeeResponseDTO> apiResponse =
                ApiResponse.<EmployeeResponseDTO>builder()
                        .success(true)
                        .message("Employee Created Successfully")
                        .data(response)
                        .build();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(apiResponse);

    }

    @GetMapping("/{id}")
    public EmployeeResponseDTO getEmployeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @GetMapping("/nosalry/{id}")
    public EmpNoSalDTO getNoSalary(@PathVariable Long id) {
        return employeeService.getNoSalary(id);
    }

    @GetMapping("/all")
    public List<EmpNoSalDTO> getALlEmployees() {
        return employeeService.getAllEmployees();
    }

    @PutMapping("/{id}")
    public EmployeeResponseDTO updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO request) {
        return employeeService.updateEmployee(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteEmp(@PathVariable Long id) {
        employeeService.deleteEmp(id);
        return "emp deleted";
    }

    @GetMapping
    public ResponseEntity<ApiResponse<org.springframework.data.domain.Page<EmployeeResponseDTO>>> getAllEmployees(
            @RequestParam(defaultValue = "8") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<EmployeeResponseDTO> employees=employeeService.getAllEmployees(page,size);
        ApiResponse<Page<EmployeeResponseDTO>> response=ApiResponse.<Page<EmployeeResponseDTO>>builder()
                .success(true)
                .message("employee fetched successfully")
                .data(employees)
                .build();
        return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<EmployeeResponseDTO> getAllemps
            (@RequestParam(defaultValue = "0") int page,
             @RequestParam(defaultValue = "5") int size){
        Page<EmployeeResponseDTO> employees=employeeService.getAllEmployees(page, size);



    }
}