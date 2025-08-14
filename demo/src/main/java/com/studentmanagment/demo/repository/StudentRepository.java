package com.studentmanagment.demo.repository;

import com.studentmanagment.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {}
