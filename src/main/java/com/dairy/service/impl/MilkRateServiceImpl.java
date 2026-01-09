package com.dairy.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dairy.dto.milkRate.MilkRateRequestDto;
import com.dairy.dto.milkRate.MilkRateResponseDto;
import com.dairy.entity.Branch;
import com.dairy.entity.MilkRate;
import com.dairy.mapper.milkRate.MilkRateMapper;
import com.dairy.repository.BranchRepository;
import com.dairy.repository.MilkRateRepository;
import com.dairy.service.MilkRateService;

import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
public class MilkRateServiceImpl implements MilkRateService{

	
	@Autowired
	private MilkRateMapper milkRateMapper;
	
	@Autowired
	private MilkRateRepository milkRateRepository;

	@Autowired
	private BranchRepository branchRepository;

	
	@Override
	public Float getMilkRateByTypeAndFatAndSNFAndBranch(String type, float fat, float snf, int branchId) {
		Optional<Branch> branchOptional = branchRepository.findById(branchId);
		if (branchOptional.isPresent()) {
			MilkRate milkRate = milkRateRepository.findByTypeAndFatAndSnfAndBranch(type,fat,snf, branchOptional.get());
			
			if (milkRate != null) {
			    
				return milkRate.getRate();
			} else {
			   
				System.out.println("Milk Rates Null");
				return null;
			}

		}
		return null;
	}



	@Override
	public boolean saveMilkRate(MilkRateRequestDto milkRateDto) {
		System.out.println("MILK RATES:"+milkRateDto);
		MilkRate milkRate = milkRateMapper.toEntity(milkRateDto);
		Optional<Branch> opt = branchRepository.findById(milkRateDto.getBranchId());
		if (opt.isPresent()) {
			milkRate.setBranch(opt.get());
			
        milkRateRepository.save(milkRate);
		return true;
		}
		return false;
	}


	 @Override
	    public List<MilkRateResponseDto> getAllMilkRates() {
	        List<MilkRate> milkRates = milkRateRepository.findAll();
	        // Use the mapper to convert entities to DTOst5 
	        return milkRates.stream()
	            .map(milkRateMapper::toDto) 
	            .collect(Collectors.toList());
	    }


	 @Override
	 public String updateMilkRates(List<MilkRateRequestDto> milkRateDtoList) {
	     if (milkRateDtoList == null || milkRateDtoList.isEmpty()) {
	         return "No milk rates to update";
	     }

	     for (MilkRateRequestDto milkRateDto : milkRateDtoList) {
	         // Find the branch entity using branchId
	         Optional<Branch> branchOptional = branchRepository.findById(milkRateDto.getBranchId());
	         if (branchOptional.isPresent()) {
	             Branch branch = branchOptional.get();
	             
	             // Check if a MilkRate entry exists based on type, fat, snf, and branch
	             Optional<MilkRate> existingRateOpt = Optional.ofNullable(milkRateRepository.findByTypeAndFatAndSnfAndBranch(
	                     milkRateDto.getAnimalType(), milkRateDto.getMilkFat(), milkRateDto.getMilkSNF(), branch));

	             MilkRate milkRate;
	             if (existingRateOpt.isPresent()) {
	                
	                 // Update the existing milk rate
	                 milkRate = existingRateOpt.get();
	                 milkRate.setRate(milkRateDto.getMilkRate());
	                 milkRate.setFat(milkRateDto.getMilkFat());
	                 milkRate.setSnf(milkRateDto.getMilkSNF());
	                 milkRate.setDate_of_rate(milkRateDto.getDate_of_rate());  // Assuming this is being set to today's date
	             } else {
	                
	                 // Create a new MilkRate entity if it doesn't exist
	                 milkRate = milkRateMapper.toEntity(milkRateDto);
	                 milkRate.setBranch(branch);  // Set the branch entity
	             }
	             
	             // Save the updated or new MilkRate to the database
	             milkRateRepository.save(milkRate);
	         } else {
	             log.error("Branch with ID {} not found", milkRateDto.getBranchId());
	             return "Branch not found for some rates";
	         }
	     }
	     
	     return "Milk rates updated successfully";
	 }




	
}
