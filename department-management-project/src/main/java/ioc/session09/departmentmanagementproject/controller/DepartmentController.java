package ioc.session09.departmentmanagementproject.controller;

import ioc.session09.departmentmanagementproject.common.response.ApiResponse;
import ioc.session09.departmentmanagementproject.dto.DepartmentDTO;
import ioc.session09.departmentmanagementproject.entity.Department;
import ioc.session09.departmentmanagementproject.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Department>> createDepartment(@Valid @RequestBody DepartmentDTO dto) {
        Department savedDepartment = departmentService.createDepartment(dto);

        ApiResponse<Department> response = new ApiResponse<>(
                "SUCCESS",
                "Khởi tạo phòng ban thành công!",
                savedDepartment
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}