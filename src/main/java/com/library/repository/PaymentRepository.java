package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.modal.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
	
	
	

}
