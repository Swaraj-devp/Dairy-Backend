package com.dairy.service;

import java.time.LocalDate;
import java.util.List;

import com.dairy.dto.feedToFarmer.FeedToFarmerRequestDto;
import com.dairy.dto.feedToFarmer.FeedToFarmerResponseDto;
import com.dairy.dto.feedToOthers.FeedToOthersRequestDto;
import com.dairy.dto.feedToOthers.FeedToOthersResponseDto;
import com.dairy.entity.FeedToFarmer;

public interface FeedToFarmerService {

	boolean addFeedToFarmer(FeedToFarmerRequestDto feedToFarmerReqDto);

	List<FeedToFarmerResponseDto> getAllFeedToFarmer(int branchId);

	FeedToFarmerResponseDto findByIdFeedTOFarmer(Long id);

	boolean updateFeedToFarmer(FeedToFarmerRequestDto feedToFarmerRequestDto);
	
	Double findTotalOfRemainingAmountByFarmerIdAndBranchId(long farmerId, int branchId, LocalDate fromDate, LocalDate toDate);

	FeedToFarmer findByFarmerId(Long farmerId);

	List<FeedToFarmer> getFarmersByFarmerId(Long farmerId);

	List<FeedToFarmerResponseDto> getRecordsDatewise(LocalDate fromDate, LocalDate toDate, int branchId, String flag);



	Double findTotalQuantityByFarmerIdAndBranchId(Long farmerId, int BranchId, LocalDate fromDate, LocalDate toDate);

	boolean addFeedToOthers(FeedToOthersRequestDto feedToOthersReqDto);

	List<FeedToOthersResponseDto> getAllFeedToOthers(int branchId);

	FeedToOthersResponseDto findByIdFeedTOOthers(long id);

	boolean updateFeedToOthers(FeedToOthersRequestDto feedToOthersRequestDto);

	
	


	

}
