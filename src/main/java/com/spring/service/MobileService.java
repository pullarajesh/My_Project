package com.spring.service;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.dto.MobileDto;
import com.spring.entity.Mobile;
import com.spring.exceptions.MobileIdIsInvalid;
import com.spring.repository.MobileRepository;

@Service
public class MobileService {

	@Autowired
	private MobileRepository mobileRepo;
	
	public Mobile add(Mobile mobile) {
		return mobileRepo.save(mobile);
	}
	
	public List<MobileDto> getAll(){
		return mobileRepo.findAll()
				.stream()
				.map(mobile->convert(mobile))
				.collect(Collectors.toList());
	}
	private MobileDto convert(Mobile mobile) {
		MobileDto mdto=new MobileDto();
		mdto.setId(mobile.getId());
		mdto.setBrand(mobile.getBrand());
		return mdto;
	}
	public Mobile getById(Integer id) {
	 return	mobileRepo.findById(id)
			 .orElseThrow(()->new MobileIdIsInvalid("Id is not found"));
	}
}
