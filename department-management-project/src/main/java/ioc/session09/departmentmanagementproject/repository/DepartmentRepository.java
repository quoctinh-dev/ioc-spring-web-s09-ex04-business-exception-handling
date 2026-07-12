package ioc.session09.departmentmanagementproject.repository;

import ioc.session09.departmentmanagementproject.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
}