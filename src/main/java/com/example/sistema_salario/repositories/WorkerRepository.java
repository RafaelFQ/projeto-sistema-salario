package com.example.sistema_salario.repositories;

import com.example.sistema_salario.entities.Department;
import com.example.sistema_salario.entities.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerRepository extends JpaRepository<Worker, Long> {
}
