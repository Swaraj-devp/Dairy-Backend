package com.dairy.dto.feedToOthers;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class FeedToOthersResponseDto {
	private Long id;
	private String personName;
	private LocalDate dateOfPurchase;
	private int quantity;
	private Float feedRate;
	private Float totalAmount;
	private Float paidAmount;
	private Float remainingAmount;
	private String remark;
	private Integer branchId;
	private Long feedCompanyId;
	private String feedCompanyName;
	
	private Long feedTypeId;
	private String feedTypeName;



}
