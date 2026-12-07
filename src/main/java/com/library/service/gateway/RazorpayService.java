package com.library.service.gateway;

import org.springframework.stereotype.Service;

import com.library.modal.User;
import com.library.payoad.gateway.PaymentLinkResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RazorpayService {

	public PaymentLinkResponse createPaymentLink(User user, Payment payment) {
		
		return null;
		
	}
	
}
