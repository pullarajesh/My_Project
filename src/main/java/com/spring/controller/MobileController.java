package com.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.dto.MobileDto;
import com.spring.entity.Mobile;
import com.spring.service.MobileService;

@RestController
public class MobileController {

	@Autowired
	private MobileService mobileService;
	
	@PostMapping("/save")
	public ResponseEntity<Mobile> save(@RequestBody Mobile mobile){
		Mobile m=mobileService.add(mobile);
		return new ResponseEntity<>(m,HttpStatus.CREATED);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<MobileDto>> getAll(){
		List<MobileDto> list=mobileService.getAll();
		return new ResponseEntity<>(list,HttpStatus.OK);
	}
	
	@GetMapping("/getByIdMobile/{id}")
	public ResponseEntity<Mobile> getById(@PathVariable Integer id){
		Mobile mobile=mobileService.getById(id);
		return new ResponseEntity<Mobile>(mobile,HttpStatus.OK);
	}
	
}
