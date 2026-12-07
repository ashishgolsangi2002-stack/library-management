package com.library.payload.response;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.library.domain.PaymentGateway;
import com.library.domain.PaymentStatus;
import com.library.domain.PaymentType;
import com.library.modal.Subscription;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class PaymentInitiateResponse {

	private Long paymentId;
	

	private String description;
	
	private PaymentGateway gateway;
	
	private Long amount;
	
	private String transactionId;
	
	private String checkoutUrl;
	
	private String message;
	
	private String gatewaySignature;
	
    private String razorpayOrderId;
	
	private String failureReason;
	
	@CreationTimestamp
	private LocalDateTime initiatedAt;
	
	private LocalDateTime completedAt;
	
	
	
	@CreationTimestamp
	private LocalDateTime createdAt;
	
	@UpdateTimestamp
	private LocalDateTime updatedAt;
	
}
