package com.library.service;

import java.util.List;

import com.library.modal.SubscriptionPlan;
import com.library.payload.dto.SubscriptionPlanDTO;

public interface SubscriptionPlanService {
	
SubscriptionPlanDTO createSubscriptionPlan(SubscriptionPlanDTO planDTO);

SubscriptionPlanDTO updateSubscriptionPlan(Long planId, SubscriptionPlanDTO planDTO );

void deleteSubscriptionPlan(Long PlanId);

List<SubscriptionPlanDTO> getAllSubscriptionPlan();

SubscriptionPlanDTO getSubscriptionPlan(Long planId);

SubscriptionPlan getBySubscriptionPlanCode(String subscriptionPlanCode) throws Exception;



}
