package com.dairy.service;

import java.time.LocalDate;
import java.util.List;

import com.dairy.dto.farmers.FarmerRequestDto;
import com.dairy.dto.farmers.FarmerResponseDto;

public interface FarmerService {

	boolean add( FarmerRequestDto dto );

	FarmerResponseDto findById( Long id, int branchId );

	List<FarmerResponseDto> findAllActive( int id );

	List<FarmerResponseDto> farmersListByRoute(int branchId, int routeId);

	boolean update(FarmerRequestDto dto);

	List<FarmerResponseDto> findAllInActiveFarmers(int id);

	long countActiveFarmersByBranchId(int branchId);

	long countInActiveFarmersByBranchId(int branchId);

	FarmerRequestDto saveAllfarmer(List<FarmerRequestDto> dto);

	List<FarmerResponseDto> findAllActiveFarmersByDateShiftAndAnimalType(int id, LocalDate date, String shift, String animalType);

}
