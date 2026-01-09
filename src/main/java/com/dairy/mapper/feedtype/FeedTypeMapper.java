package com.dairy.mapper.feedtype;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.dairy.dto.feedcompany.FeedCompanyRequestDto;
import com.dairy.dto.feedtype.FeedTypeRequestDto;
import com.dairy.dto.feedtype.FeedTypeResponseDto;
import com.dairy.entity.Branch;
import com.dairy.entity.FeedCompany;
import com.dairy.entity.FeedType;

@Component
public class FeedTypeMapper {

	public FeedType toEntity(FeedTypeRequestDto dto) {
		if (dto == null) {
			return null;
		}
		FeedType feedType = new FeedType();
		feedType.setType(dto.getType());
		feedType.setId(dto.getId());
		feedType.setRemark(dto.getRemark());
		return feedType;
	}

	public FeedTypeResponseDto toFeedTypeResponse(FeedType feedType) {
		FeedTypeResponseDto feedTypeResponseDto = new FeedTypeResponseDto();
		feedTypeResponseDto.setId(feedType.getId());
		feedTypeResponseDto.setType(feedType.getType());
		feedTypeResponseDto.setFeedCompanyId(feedType.getFeedcompany().getId());
		feedTypeResponseDto.setFeedCompanyName(feedType.getFeedcompany().getName());
		feedTypeResponseDto.setRemark(feedType.getRemark());
		
		if(feedType.getBranch()!=null){
			feedTypeResponseDto.setBranchId(feedType.getBranch().getId());
			
		}

		return feedTypeResponseDto;

	}

	public List<FeedTypeResponseDto> toList(List<FeedType> list) {
		List<FeedTypeResponseDto> dto = new ArrayList<>();
		for (FeedType feedType : list) {
			dto.add(toFeedTypeResponse(feedType));

		}
		return dto;

	}

	
	public List<FeedType> listToentity(List<FeedTypeRequestDto> dtoList) {
		List<FeedType> feedType = new ArrayList<>();
		for(FeedTypeRequestDto dto : dtoList) {
			feedType.add(toEntitylist(dto));
		}
		return feedType;
	}

	private FeedType toEntitylist(FeedTypeRequestDto dto) {
		FeedType feedType = new FeedType();
		Branch branch = new Branch();
		FeedCompany fc=new FeedCompany();
		
		feedType.setId(dto.getId());
		feedType.setType(dto.getType());
		fc.setId(dto.getFeedCompanyId());
		feedType.setFeedcompany(fc);
		branch.setId(dto.getBranchId());
		feedType.setBranch(branch);
		
		return feedType;
	}
}
