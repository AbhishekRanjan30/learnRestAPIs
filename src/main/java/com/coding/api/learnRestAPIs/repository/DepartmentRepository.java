package com.coding.api.learnRestAPIs.repository;

import com.coding.api.learnRestAPIs.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Long> {


}
