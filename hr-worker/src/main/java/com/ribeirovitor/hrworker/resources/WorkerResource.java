package com.ribeirovitor.hrworker.resources;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ribeirovitor.hrworker.entities.Worker;
import com.ribeirovitor.hrworker.repositories.WorkerRepository;

@RestController
@RequestMapping(value = "/workers")
public class WorkerResource {
	
	private WorkerRepository repository;
	
	public WorkerResource(WorkerRepository repository) {
		this.repository = repository;
	}
	
	@GetMapping
	public ResponseEntity<List<Worker>> findAll(){
		 
		List<Worker> workers = repository.findAll();
		return ResponseEntity.ok(workers);
	}
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<Worker> findById(@PathVariable Long id){
		 
		Worker worker = repository.findById(id).get();
		return ResponseEntity.ok(worker);
	}

}
