package com.library.service.gateway;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.library.configuration.RazorpayConfig;
import com.library.domain.PaymentType;
import com.library.modal.Payment;
import com.library.modal.SubscriptionPlan;
import com.library.modal.User;
import com.library.payoad.gateway.PaymentLinkResponse;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class RazorpayService {

	private final SubscriptionPlanService subscriptionPlanService;
	
	@Value("${razorpay.key.id}")
	private String razorpayKeyId;
	
    @Value("${razorpay.key.secret}")
    	private String razorpayKeySecret;
    
    @Value("{razorpay.callback.base.url:http://localhost:5173}")
    private String callbackBaseUrl;
    
	public PaymentLinkResponse createPaymentLink(User user, Payment payment)  {
		

		try {
			RazorpayClient razorpayClient = new RazorpayClient(razorpayKeyId, razorpayKeySecret);
			
			Long amountInPaisa= payment.getAmount()*(new java.math.BigDecimal("100")).intValue();

			JSONObject paymentLinkRequest = new JSONObject();
			paymentLinkRequest.put("amount",amountInPaisa);
			paymentLinkRequest.put("currency", "INR");
			paymentLinkRequest.put("description", payment.getDescription());
			
			JSONObject customer= new JSONObject();
			customer.put("name",user.getFullName());
			customer.put("email", user.getPhone());
			
			if(user.getPhone()!=null) {
				customer.put("contact", user.getPhone());
			}
			
			paymentLinkRequest.put("customer", customer);
			
		JSONObject notify= new JSONObject();
		notify.put("email", true);
		notify.put("sms", user.getPhone()!=null);
		paymentLinkRequest.put("notify", notify);)
		
// Enable reminders
paymentLinkRequest.put("reminder_enabler", true);

//Callback configuration
String successUrl= callbackBaseUrl + "/payment-success"  + payment.getId();
String cancelUrl= callbackBaseUrl + "/payment-cancelled" + payment.getId();

paymentLinkRequest.put("callback_url", successUrl);
paymentLinkRequest.put("callback_method", "get");

JSONObject notes= new JSONObject();
notes.put("User_id", user.getId());
notes.put("payment_id", payment.getId());
			
if(payment.getPaymentType()==PaymentType.MEMBERSHIP) {
	notes.put("subscription_id", payment.getSubscription().getId());
	notes.put("plan", payment.getSubscription().getPlan().getPlanCode());
	notes.put("type", PaymentType.MEMBERSHIP);
	
}else if(payment.getPaymentType()==PaymentType.FINE) {
	//todo
	notes.put("fine_id", payment.getFine().getId());
	notes.put("type", PaymentType.FINE);
}
paymentLinkRequest.put("notes", notes);

PaymentLink paymentLink= razorpayClient.paymentLink.create(paymentLinkRequest);

String paymentUrl= paymentLink.get("short_url");
String paymentLinkId= paymentLink.get("id");

PaymentLinkResponse response= new PaymentLinkResponse();
response.setPayment_link_url(paymentUrl);
response.setPayment_link_id(paymentLinkId);
return response;


		} catch (RazorpayException e) {
			throw new RuntimeException(e);
		}
	}

	public JSONObject fetchPaymentDetails(String paymentId) throws Exception{
		
		try {
			RazorpayClient razorpay= new RazorpayClient(razorpayKeyId, razorpayKeySecret);
			com.razorpay.Payment payment= razorpay.payments.fetch(paymentId);
			
			return payment.toJson();
			
		} catch(RazorpayException e) {
			
			throw new Exception("Failed to fetch payment details:" + e.getMessage, e);
		}
		
	}
	
	//Check payment is valid or not.
	public boolean isValidPayment(String paymentId) {
		try {
			JSONObject paymentDetails= fetchPaymentDetails(paymentId);
			
			String status= paymentDetails.optString("status");
			long amount= paymentDetails.optLong("amount");
			long amountInRupees= amount/100;
			
			JSONObject notes= notes.getJSONObject("notes");
			String paymentType= notes.optString("type");
			
			//Check Status
			if(!"captured".equalsIgnoreCase(status)) {
				
				return false;
			}
			
			//Check expected amount
			if(paymentType.equals(PaymentType.MEMBERSHIP.toString())) {
			String plancode= notes.optString("plan");
				SubscriptionPlan subscriptionPlan= subscriptionPlanService.getPlanByCode(planCode);
				return amountInRupees==subscriptionPlan.getPrice();
				}
			else if(paymentType.equals(PaymentType.FINE.toString())) {
				Long fineId= notes.optLong("fine_id");
				Fine fine= fineRepository.findById(fineId).orElseThrow(
						() -> new FineException("Fine not found with id: ") 
						);
				return fine.getAmount()==amountInRupees;
			}
		}
	}

}