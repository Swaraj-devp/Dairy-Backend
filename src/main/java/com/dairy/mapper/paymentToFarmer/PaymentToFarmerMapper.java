package com.dairy.mapper.paymentToFarmer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.dairy.dto.paymentToFarmer.PaymentToFarmerRequestDto;
import com.dairy.dto.paymentToFarmer.PaymentToFarmerResponseDto;
import com.dairy.entity.Branch;
import com.dairy.entity.Farmer;
import com.dairy.entity.PaymentToFarmer;

@Component
public class PaymentToFarmerMapper {

	
	public PaymentToFarmer toEntity(PaymentToFarmerRequestDto requestdto) {

		if (requestdto == null) {
			return null;
		}
		PaymentToFarmer paymentToFarmer = new PaymentToFarmer();

		
		paymentToFarmer.setInvoice_date(requestdto.getInvoice_date());
		paymentToFarmer.setFrom_date(requestdto.getFrom_date());
		paymentToFarmer.setTo_date(requestdto.getTo_date());	
		paymentToFarmer.setAmount(requestdto.getAmount());
		
		
		paymentToFarmer.setTotal_collected_milk(requestdto.getTotal_collected_milk());
		paymentToFarmer.setMilktype(requestdto.getMilktype());
		paymentToFarmer.setFeed_deduction(requestdto.getFeed_deduction());
		paymentToFarmer.setAdvance_deduction(requestdto.getAdvance_deduction());
		paymentToFarmer.setTotal_remaining_advance(requestdto.getTotal_remaining_advance());
		paymentToFarmer.setTotal_feed_quantity(requestdto.getTotal_feed_quantity());
		paymentToFarmer.setPayment_method(requestdto.getPayment_method());
		paymentToFarmer.setPayment_note(requestdto.getPayment_note());
		return paymentToFarmer;

	}
	
	
	public PaymentToFarmerResponseDto toResponseDto( PaymentToFarmer payment ) {
		
		PaymentToFarmerResponseDto responseDto = new PaymentToFarmerResponseDto();
		responseDto.setId( payment.getId() );
		responseDto.setInvoice_date(payment.getInvoice_date());
		responseDto.setFrom_date(payment.getFrom_date());
		responseDto.setTo_date(payment.getTo_date());
		responseDto.setAmount(payment.getAmount());
		responseDto.setFarmer(payment.getFarmer().getId());
		responseDto.setFarmerName(payment.getFarmer().getName());
		responseDto.setBranch(payment.getBranch().getId());
		responseDto.setTotal_collected_milk(payment.getTotal_collected_milk());
		responseDto.setMilktype(payment.getMilktype());
		responseDto.setFeed_deduction(payment.getFeed_deduction());
		responseDto.setAdvance_deduction(payment.getAdvance_deduction());
		responseDto.setTotal_remaining_advance(payment.getTotal_remaining_advance());
		responseDto.setTotal_feed_quantity(payment.getTotal_feed_quantity());
		responseDto.setPayment_method(payment.getPayment_method());
		responseDto.setPayment_note(payment.getPayment_note());
		
		return responseDto;

	}
	
	
	
	public List<PaymentToFarmerResponseDto> toList( List<PaymentToFarmer> paymentList ) {
		return paymentList.stream()
				.map( this::toResponseDto )
				.collect( Collectors.toList() );
	}


	public List<PaymentToFarmer> listToentity(List<PaymentToFarmerRequestDto> dtoList) {
		
		 List<PaymentToFarmer> paymentToFarmer = new ArrayList<>();
		for (PaymentToFarmerRequestDto entity : dtoList) {
			paymentToFarmer.add(toEntitySave(entity));
		}
		return paymentToFarmer;
	}


	private PaymentToFarmer toEntitySave(PaymentToFarmerRequestDto entity) {

		PaymentToFarmer payment=new PaymentToFarmer();
		Farmer farmer=new Farmer();
		Branch b = new Branch();
		payment.setId(entity.getId());
		payment.setInvoice_date(entity.getInvoice_date());
		payment.setTo_date(entity.getTo_date());
		payment.setFrom_date(entity.getFrom_date());
		payment.setAmount(entity.getAmount());
		farmer.setId(entity.getFarmer());
		payment.setFarmer(farmer);
		b.setId(entity.getBranch());
		payment.setBranch(b);
		payment.setTotal_collected_milk(entity.getTotal_collected_milk());
		payment.setMilktype(entity.getMilktype());
		payment.setFeed_deduction(entity.getFeed_deduction());
		payment.setAdvance_deduction(entity.getAdvance_deduction());
		payment.setPayment_method(entity.getPayment_method());
		payment.setPayment_note(entity.getPayment_note());
		return payment;
	}

}
