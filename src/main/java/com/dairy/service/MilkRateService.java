package com.dairy.service;

import java.util.List;

import com.dairy.dto.milkRate.MilkRateRequestDto;
import com.dairy.dto.milkRate.MilkRateResponseDto;

public interface MilkRateService {

	Float getMilkRateByTypeAndFatAndSNFAndBranch(String type, float fat, float snf, int branchId);

	boolean saveMilkRate(MilkRateRequestDto milkRate);
	
	    // New method to fetch all milk rates as DTOs
	    List<MilkRateResponseDto> getAllMilkRates();
	    String updateMilkRates(List<MilkRateRequestDto> milkRateDtoList);
}
