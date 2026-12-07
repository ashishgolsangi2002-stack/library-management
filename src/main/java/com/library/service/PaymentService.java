package com.library.service;

import java.awt.print.Pageable;

import org.hibernate.query.Page;

import com.library.payload.dto.PaymentDTO;
import com.library.payload.request.PaymentInitiateRequest;
import com.library.payload.request.PaymentVerifyRequest;
import com.library.payload.response.PaymentInitiateResponse;

public interface PaymentService {

	PaymentInitiateResponse initiatePayment(PaymentInitiateRequest req);
	
	PaymentDTO verifyPayment(PaymentVerifyRequest req);
	
	
	
	Page getAllPayments(Pageable pageable);
	
	
	
}
