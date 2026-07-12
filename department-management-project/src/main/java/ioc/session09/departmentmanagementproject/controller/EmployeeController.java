package ioc.session09.departmentmanagementproject.controller;

import ioc.session09.departmentmanagementproject.common.response.ApiResponse;
import ioc.session09.departmentmanagementproject.dto.EmployeeCreateDTO;
import ioc.session09.departmentmanagementproject.entity.Employee;
import ioc.session09.departmentmanagementproject.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(@Valid @RequestBody EmployeeCreateDTO dto) {
        Employee savedEmployee = employeeService.createEmployee(dto);

        ApiResponse<Employee> response = new ApiResponse<>(
                "SUCCESS",
                "Thêm mới nhân viên thành công!",
                savedEmployee
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}