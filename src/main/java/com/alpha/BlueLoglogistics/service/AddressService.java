package com.alpha.BlueLoglogistics.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
import com.alpha.BlueLoglogistics.Exception.AddressWithIdNotFoundException;
import com.alpha.BlueLoglogistics.entity.Address;
import com.alpha.BlueLoglogistics.repository.AddressRepository;

@Service
public class AddressService {
	
	@Autowired
	private AddressRepository addressrepository;
	
   ResponseStrcture<Address> rsaddress=new ResponseStrcture<Address>();
   
   
	public ResponseEntity<ResponseStrcture<Address>> saveAddress(Address a) {
		addressrepository.save(a);
		rsaddress.setStatuscode(HttpStatus.OK.value());
		rsaddress.setMeassage("Adress Saved");
		rsaddress.setData(a);
		
		return new ResponseEntity<ResponseStrcture<Address>>(rsaddress, HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStrcture<Address>> findAddress(int id) {
		Address a=addressrepository.findById(id).orElseThrow(()->new AddressWithIdNotFoundException("Address with id"+id+"Not Found"));
		rsaddress.setStatuscode(HttpStatus.OK.value());
		rsaddress.setMeassage("Address With id"+id+"Not found");
		rsaddress.setData(a);
		
		return new ResponseEntity<ResponseStrcture<Address>>(rsaddress, HttpStatus.OK);
		
	}


	public ResponseEntity<ResponseStrcture<Address>> deleteAddress(int id) {
		Address a=addressrepository.findById(id).orElseThrow(()->new AddressWithIdNotFoundException("Address with id"+id+"Not Found"));
		addressrepository.delete(a);
		rsaddress.setStatuscode(HttpStatus.OK.value());
		rsaddress.setMeassage("Address With id"+id+"Not found");
		rsaddress.setData(a);
		
		return new ResponseEntity<ResponseStrcture<Address>>(rsaddress, HttpStatus.OK);
		
		
	}
	
	

}