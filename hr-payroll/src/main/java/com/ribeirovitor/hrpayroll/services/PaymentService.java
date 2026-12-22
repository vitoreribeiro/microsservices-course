package com.ribeirovitor.hrpayroll.services;

import org.springframework.stereotype.Service;

import com.ribeirovitor.hrpayroll.entities.Payment;
import com.ribeirovitor.hrpayroll.entities.Worker;
import com.ribeirovitor.hrpayroll.feignclients.WorkerFeignClient;

@Service
public class PaymentService {
	
	private WorkerFeignClient workerFeignClient;
	
	public PaymentService(WorkerFeignClient workerFeignClient) {
		this.workerFeignClient = workerFeignClient;
	}
	
	public Payment getPayment(Long workerId, Integer days) {
				
		Worker worker = workerFeignClient.findById(workerId).getBody();
		return new Payment(worker.getName(), worker.getDailyIncome(), days);
	}

}
