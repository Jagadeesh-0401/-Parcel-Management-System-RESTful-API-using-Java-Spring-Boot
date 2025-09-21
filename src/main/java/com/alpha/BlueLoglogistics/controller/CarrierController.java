package com.alpha.BlueLoglogistics.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
import com.alpha.BlueLoglogistics.entity.Carrier;
import com.alpha.BlueLoglogistics.service.CarrierService;

import jakarta.validation.Valid;

@RestController
public class CarrierController {

	@Autowired
	private CarrierService carrierService;
	
	@PostMapping("/addcarrier")
	public ResponseEntity<ResponseStrcture<Carrier>> addCarrier( @RequestBody @Valid Carrier c) {
		 return carrierService.saveCarrier(c);
	}
	
	@GetMapping("/findcarrier/{id}")
	public ResponseEntity<ResponseStrcture<Carrier>> findCarrier(@PathVariable int id) {
		 return carrierService.getCarrier(id);
	}
	
	@DeleteMapping("/deletecarrier/{id}")
	public ResponseEntity<ResponseStrcture<Carrier>> removeCarrier(@PathVariable int id) {
		 return carrierService.deleteCarrier(id);
	}
}
