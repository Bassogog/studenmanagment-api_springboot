package com.studentmanagment.demo.repository;

import com.studentmanagment.demo.model.Specialty;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpecialtyRepository extends JpaRepository<Specialty, Long> {}

