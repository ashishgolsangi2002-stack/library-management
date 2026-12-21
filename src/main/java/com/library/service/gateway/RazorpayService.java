package com.library.service.gateway;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.library.configuration.RazorpayConfig;
import com.library.modal.Payment;
import com.library.modal.User;
import com.library.payoad.gateway.PaymentLinkResponse;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class RazorpayService {

	
	@Value("${razorpay.key.id}")
	private String razorpayKeyId;
	
    @Value("${razorpay.key.secret}")
    	private String razorpayKeySecret;
    	
	public PaymentLinkResponse createPaymentLink(User user, Payment payment) {
		

		try {
			RazorpayClient client = new RazorpayClient(razorpayKeyId, razorpayKeySecret);
			
			Long amountInPaisa= payment.getAmount()*(new java.math.BigDecimal("100")).intValue();

			JSONObject paymentLinkRequest = new JSONObject();
			paymentLinkRequest.put("amount",amountInPaisa);
			paymentLinkRequest.put("currency", "INR");
			paymentLinkRequest.put("description", payment.getDescription());
			
			JSONObject customer= new JSONObject();
			
			
		} catch (RazorpayException e) {
			throw new RuntimeException(e);
		}
	}

	private boolean isBlank(String value) {
		return value == null || value.isBlank();
	}

}