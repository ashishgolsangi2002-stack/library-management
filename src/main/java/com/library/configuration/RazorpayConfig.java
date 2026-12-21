package com.library.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ConfigurationProperties(prefix = "razorpay")
public class RazorpayConfig {

	private String keyId;
	private String keySecret;
	private String currency = "INR";

}
