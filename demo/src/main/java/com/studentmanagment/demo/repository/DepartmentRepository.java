package com.studentmanagment.demo.repository;

import com.studentmanagment.demo.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}

