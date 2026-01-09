package com.dairy.mapper.equipment;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.dairy.dto.equipment.EquipmentRequestDto;
import com.dairy.dto.equipment.EquipmentResponseDto;
import com.dairy.dto.farmers.FarmerRequestDto;
import com.dairy.entity.Bank;
import com.dairy.entity.Branch;
import com.dairy.entity.Equipment;
import com.dairy.entity.Farmer;
import com.dairy.entity.Route;

@Component
public class EquipmentMapper {
	public Equipment toEntity(EquipmentRequestDto equipmentRequestDto ) {
		if ( equipmentRequestDto == null ) {
			return null;
		}

		 Equipment  equipment = new  Equipment();
		 equipment.setId( equipmentRequestDto.getId() );
		 equipment.setName( equipmentRequestDto.getName() );
		 equipment.setDateOfPurchase( equipmentRequestDto.getDateOfPurchase() );
		 equipment.setQuantity( equipmentRequestDto.getQuantity() );
		 equipment.setPrice( equipmentRequestDto.getPrice() );
		 equipment.setTotalAmount( equipmentRequestDto.getTotalAmount() );
		 equipment.setRemark(equipmentRequestDto.getRemark());

		return equipment;
	}

	public EquipmentResponseDto toEquipmentResponseDto( Equipment equipment ) {
		if ( equipment == null ) {
			return null;
		}

		EquipmentResponseDto responseDto = new EquipmentResponseDto();
		responseDto.setId( equipment.getId() );
		responseDto.setName( equipment.getName() );
		responseDto.setDateOfPurchase( equipment.getDateOfPurchase() );
		responseDto.setQuantity( equipment.getQuantity() );
		responseDto.setPrice( equipment.getPrice() );
		responseDto.setTotalAmount( equipment.getTotalAmount() );
		responseDto.setBranchId(equipment.getBranch().getId());
		responseDto.setRemark(equipment.getRemark());
		

		return responseDto;
	}

	public List<EquipmentResponseDto> toList( List<Equipment> list ) {
		List<EquipmentResponseDto> dtos = new ArrayList<>();
		for ( Equipment entity : list ) {
			dtos.add( toEquipmentResponseDto( entity ) );
		}
		return dtos;

	}

	public List<Equipment> listToentity(List<EquipmentRequestDto> dto) {
		List<Equipment> equipment = new ArrayList<>();
		
		for (EquipmentRequestDto entity : dto) {
			equipment.add(toEntitySave(entity));
		}
		return equipment;
	}

	private Equipment toEntitySave(EquipmentRequestDto entity) {
		Equipment equipment = new Equipment();
		Branch b = new Branch();
		Route r = new Route();
		Bank bank = new Bank();
		equipment.setId( entity.getId() );
		equipment.setName( entity.getName() );
		equipment.setDateOfPurchase( entity.getDateOfPurchase());
	
		equipment.setQuantity( entity.getQuantity() );
		equipment.setPrice( entity.getPrice() );
		equipment.setTotalAmount(entity.getTotalAmount());
		b.setId(entity.getBranchId());
		equipment.setBranch(b);
				
		return equipment;
	}

}
