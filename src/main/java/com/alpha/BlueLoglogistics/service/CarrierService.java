package com.alpha.BlueLoglogistics.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
import com.alpha.BlueLoglogistics.Exception.CarrierWithIdNotFoundException;
import com.alpha.BlueLoglogistics.entity.Carrier;
import com.alpha.BlueLoglogistics.repository.CarrierRepository;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Service
public class CarrierService {
	@Autowired
	private CarrierRepository carrierrepository;
	
	ResponseStrcture<Carrier> rscarrier=new ResponseStrcture<Carrier>();

	public ResponseEntity<ResponseStrcture<Carrier>> saveCarrier(Carrier c) {
		carrierrepository.save(c);
		rscarrier.setStatuscode(HttpStatus.OK.value());
		rscarrier.setMeassage("Carrier Saved");
		rscarrier.setData(c);
		
		return new ResponseEntity<ResponseStrcture<Carrier>>(rscarrier, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStrcture<Carrier>> getCarrier(int id) {
		
		Carrier c=carrierrepository.findById(id).orElseThrow(()-> new CarrierWithIdNotFoundException("Carrier with "+id+"Not Found"));
		rscarrier.setStatuscode(HttpStatus.NOT_FOUND.value());
		rscarrier.setMeassage("Carrier with"+id+"Not Found");
		rscarrier.setData(c);
		
		return new ResponseEntity<ResponseStrcture<Carrier>>(rscarrier,HttpStatus.NOT_FOUND);
	}

	public ResponseEntity<ResponseStrcture<Carrier>> deleteCarrier(int id) {
		Carrier c=carrierrepository.findById(id).orElseThrow(()-> new CarrierWithIdNotFoundException("Carrier with "+id+"Not Found"));
		carrierrepository.delete(c);
		rscarrier.setStatuscode(HttpStatus.OK.value());
		rscarrier.setMeassage("Carrier Deleted");
		rscarrier.setData(c);
		
		return new ResponseEntity<ResponseStrcture<Carrier>>(rscarrier,HttpStatus.NOT_FOUND);
		
	}

	

	
}
