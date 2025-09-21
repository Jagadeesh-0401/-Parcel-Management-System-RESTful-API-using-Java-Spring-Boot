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
import com.alpha.BlueLoglogistics.entity.Driver;
import com.alpha.BlueLoglogistics.service.DriverService;

import jakarta.validation.Valid;

@RestController
public class DriverController {
	@Autowired
	private DriverService driverService;
	
	@PostMapping("/adddriver")
	public ResponseEntity<ResponseStrcture<Driver>> addDriver(@RequestBody @Valid Driver d) {
		 return driverService.saveDriver(d);
	}
	
	@GetMapping("/finddriver/{id}")
	public ResponseEntity<ResponseStrcture<Driver>> findDriver(@PathVariable int id) {
		 return driverService.getDriver(id);
	}
	
	@DeleteMapping("/deletedriver/{id}")
	public ResponseEntity<ResponseStrcture<Driver>> removeDriver(@PathVariable int id) {
		 return driverService.deleteDriver(id);
	}
	
	@PutMapping("/updatedriver/{did}/assigntruck/{tid}/assigncarrier/{cid}")
	public ResponseEntity<ResponseStrcture<Driver>> updateDriver(@PathVariable int did,@PathVariable int tid,@PathVariable int cid) {
		 return driverService.modifyDriver(did,tid,cid);
	}
	
}
