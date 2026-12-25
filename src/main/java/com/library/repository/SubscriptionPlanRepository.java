package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.modal.SubscriptionPlan;

public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlan, Long> {

	Boolean existsByPlanCode(String planCode);

	SubscriptionPlan findByPlanCode(String planCode);
	
}
