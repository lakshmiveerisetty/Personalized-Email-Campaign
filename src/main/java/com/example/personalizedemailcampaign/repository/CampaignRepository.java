package com.example.personalizedemailcampaign.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.personalizedemailcampaign.model.CampaignResult;

public interface CampaignRepository extends JpaRepository<CampaignResult, String> {
	void deleteById(String campaignId);
}
