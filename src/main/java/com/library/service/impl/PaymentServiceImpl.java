package com.library.service.impl;

import java.awt.print.Pageable;

import org.hibernate.query.Page;
import org.springframework.stereotype.Service;

import com.library.modal.Payment;
import com.library.modal.User;
import com.library.payload.dto.PaymentDTO;
import com.library.payload.request.PaymentInitiateRequest;
import com.library.payload.request.PaymentVerifyRequest;
import com.library.payload.response.PaymentInitiateResponse;
import com.library.repository.PaymentRepository;
import com.library.repository.UserRepository;
import com.library.service.PaymentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

	private final UserRepository userRepository;
	
	@Override
	public PaymentInitiateResponse initiatePayment(PaymentInitiateRequest request) {
		// TODO Auto-generated method stub
		User user= userRepository.findById(request.getUserId()).get();
		
		Payment payment=new Payment();
		payment.setUser(user);
		payment.setPaymentType(request.getPaymentType());
		payment.setGateway(request.getGateway());
		payment.setAmount(request.getAmount());
		payment.setCurrency(request.getCurrency()!=null ? request.getCurrency() : "INR");
		payment.setDescription(request.getDescription());
		payment.setStatus(PaymentStatus.PENDING);
		payment.setTransactionId("TXN" + UUID.randomUUID());
		payment.setInitiatedAt(LocalDateTime.now());
		
		if(request.getPaymentType()!=null) {
			Subscription sub= subscriptionRepository
					.findById(request.getSubscriptionId())
					.orElseThrow(()-> new Exception("Subscription not found"));
			payment.setSubscription(sub);
		}
		payment=paymentRepository.save(payment);
		return null;
	}

	@Override
	public PaymentDTO verifyPayment(PaymentVerifyRequest req) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Page getAllPayments(Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

}
