package ioc.session09.departmentmanagementproject.service;

import ioc.session09.departmentmanagementproject.dto.DepartmentDTO;
import ioc.session09.departmentmanagementproject.entity.Department;
import ioc.session09.departmentmanagementproject.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public Department createDepartment(DepartmentDTO dto) {
        Department department = new Department();
        department.setName(dto.getName());
        department.setDescription(dto.getDescription());

        return departmentRepository.save(department);
    }
}