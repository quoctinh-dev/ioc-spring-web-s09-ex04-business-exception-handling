package ioc.session09.departmentmanagementproject.service;

import ioc.session09.departmentmanagementproject.dto.EmployeeCreateDTO;
import ioc.session09.departmentmanagementproject.entity.Department;
import ioc.session09.departmentmanagementproject.entity.Employee;
import ioc.session09.departmentmanagementproject.exception.DuplicateResourceException;
import ioc.session09.departmentmanagementproject.exception.ResourceNotFoundException;
import ioc.session09.departmentmanagementproject.repository.DepartmentRepository;
import ioc.session09.departmentmanagementproject.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public Employee createEmployee(EmployeeCreateDTO dto) {
        if (employeeRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email đã được sử dụng");
        }

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Phòng ban không tồn tại"));

        Employee employee = new Employee();
        employee.setFullName(dto.getFullName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }
}