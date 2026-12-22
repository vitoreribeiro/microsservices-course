package com.ribeirovitor.hrworker.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ribeirovitor.hrworker.entities.Worker;

public interface WorkerRepository extends JpaRepository<Worker, Long>{

}
