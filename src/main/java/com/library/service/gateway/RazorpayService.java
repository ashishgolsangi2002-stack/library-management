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
			paymentLinkRequest.put("name", user.getFullName());
			customer.put("email", user.getEmail());
			customer.put("contact", user.getPhone());
			request.put("customer", customer);

			PaymentLink link = client.paymentLink.create(request);

			PaymentLinkResponse response = new PaymentLinkResponse();
			response.setPayment_link_id(link.get("id").toString());
			response.setPayment_link_url(link.get("short_url").toString());
			return response;
		} catch (RazorpayException e) {
			throw new RuntimeException(e);
		}
	}

	private boolean isBlank(String value) {
		return value == null || value.isBlank();
	}

}