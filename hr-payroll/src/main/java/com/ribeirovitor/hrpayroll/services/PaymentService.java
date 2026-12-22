package com.ribeirovitor.hrpayroll.services;

import org.springframework.stereotype.Service;

import com.ribeirovitor.hrpayroll.entities.Payment;

@Service
public class PaymentService {
	
	public Payment getPayment(Long workerId, Integer days) {
			
		return new Payment("Bob", 200.0, days);
	}

}
