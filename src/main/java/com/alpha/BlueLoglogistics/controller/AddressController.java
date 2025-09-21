package com.alpha.BlueLoglogistics.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
import com.alpha.BlueLoglogistics.entity.Address;
import com.alpha.BlueLoglogistics.service.AddressService;

import jakarta.validation.Valid;

@RestController
public class AddressController {

	@Autowired
	private AddressService addresservice;
	
	@PostMapping("/addaddress")
	public ResponseEntity<ResponseStrcture<Address>> addAddress(@RequestBody @Valid Address a) {
		 return addresservice.saveAddress(a);
	}
	
	@GetMapping("/findaddress/{id}")
	public ResponseEntity<ResponseStrcture<Address>> getAddress(@PathVariable int id) {
		 return addresservice.findAddress(id);
	}
	
	@DeleteMapping("/deleteaddress")
	public ResponseEntity<ResponseStrcture<Address>> removeAddress(@PathVariable int id) {
		 return addresservice.deleteAddress(id);
	}
}
