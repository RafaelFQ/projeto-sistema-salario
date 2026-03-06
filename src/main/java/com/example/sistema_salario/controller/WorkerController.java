package com.example.sistema_salario.controller;

import com.example.sistema_salario.dto.WorkerIncomeDTO;
import com.example.sistema_salario.entities.Worker;
import com.example.sistema_salario.repositories.WorkerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/workers")
public class WorkerController {

    @Autowired
    private WorkerRepository workerRepository;

    @GetMapping(value = "/{id}/income/{year}/{month}")
    public WorkerIncomeDTO getIncome(
            @PathVariable Long id,
            @PathVariable Integer year,
            @PathVariable Integer month) {

        Worker worker = workerRepository.findById(id).get();

        return new WorkerIncomeDTO(worker.getName(), worker.getDepartment().getName(), worker.income(year, month));

        /*
         * http://localhost:8080/workers/1/income/2018/8
         * http://localhost:8080/workers/1/income/2018/6
         * http://localhost:8080/workers/1/income/2020/5
         */

    }
}
