package com.dairy.mapper.feedToOthers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.dairy.dto.feedToOthers.FeedToOthersRequestDto;
import com.dairy.dto.feedToOthers.FeedToOthersResponseDto;
import com.dairy.entity.FeedToOthers;

@Component
public class FeedToOthesMapper {
	
	public FeedToOthers toEntity(FeedToOthersRequestDto feedToOthersRequestDto){
		
		   if(feedToOthersRequestDto==null){
			   return null;
		   }
		   
		   FeedToOthers feedToOthers=new FeedToOthers();
		   
		   feedToOthers.setId(feedToOthersRequestDto.getId());
		   feedToOthers.setPersonName(feedToOthersRequestDto.getPersonName());
		   feedToOthers.setDateOfPurchase(feedToOthersRequestDto.getDateOfPurchase());
		   feedToOthers.setQuantity(feedToOthersRequestDto.getQuantity());
		   feedToOthers.setFeedRate(feedToOthersRequestDto.getFeedRate());
		   feedToOthers.setTotalAmount(feedToOthersRequestDto.getTotalAmount());
		   feedToOthers.setPaidAmount(feedToOthersRequestDto.getPaidAmount());
		   feedToOthers.setRemainingAmount(feedToOthersRequestDto.getRemainingAmount());
		   feedToOthers.setRemark(feedToOthersRequestDto.getRemark());
			return feedToOthers;
			
		}
		
		public FeedToOthersResponseDto toFeedToOthersResponseDto(FeedToOthers feedToOthers){
			
			if(feedToOthers==null){
				
				return null;
			}		
			FeedToOthersResponseDto feedToOthersResponseDto=new FeedToOthersResponseDto();
			feedToOthersResponseDto.setId(feedToOthers.getId());
			feedToOthersResponseDto.setPersonName(feedToOthers.getPersonName());
			feedToOthersResponseDto.setDateOfPurchase(feedToOthers.getDateOfPurchase());
			feedToOthersResponseDto.setQuantity(feedToOthers.getQuantity());
			feedToOthersResponseDto.setFeedRate(feedToOthers.getFeedRate());
			feedToOthersResponseDto.setTotalAmount(feedToOthers.getTotalAmount());
			feedToOthersResponseDto.setPaidAmount(feedToOthers.getPaidAmount());
			feedToOthersResponseDto.setRemainingAmount(feedToOthers.getRemainingAmount());
			feedToOthersResponseDto.setRemark(feedToOthers.getRemark());
			
			if(feedToOthers.getBranch()!=null){
				feedToOthersResponseDto.setBranchId(feedToOthers.getBranch().getId());
			}
			if(feedToOthers.getFeedCompany()!=null){
				feedToOthersResponseDto.setFeedCompanyId(feedToOthers.getFeedCompany().getId());
				feedToOthersResponseDto.setFeedCompanyName(feedToOthers.getFeedCompany().getName());
			}
			if(feedToOthers.getFeedType()!=null){
				feedToOthersResponseDto.setFeedTypeId(feedToOthers.getFeedType().getId());
				feedToOthersResponseDto.setFeedTypeName(feedToOthers.getFeedType().getType());
			}
			
	        
			return feedToOthersResponseDto;
			
		}
		
		public List<FeedToOthersResponseDto> toList(List<FeedToOthers> list){
			List<FeedToOthersResponseDto> dtos= new ArrayList<>();
			for(FeedToOthers entity:list){
			dtos.add(toFeedToOthersResponseDto(entity));
			}
			return dtos;
			
			
		}


}
