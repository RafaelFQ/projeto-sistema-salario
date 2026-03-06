package com.example.sistema_salario.repositories;

import com.example.sistema_salario.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
