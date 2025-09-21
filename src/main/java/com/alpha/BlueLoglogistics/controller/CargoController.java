package com.alpha.BlueLoglogistics.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.BlueLoglogistics.service.CargoService;

@RestController
public class CargoController {
	@Autowired
	private CargoService cargoservice;
	
//	public ResponseEntity<ResponseStrcture<Cargo>> addCargo(@RequestBody Cargo cargo) {
//		 return cargoservice.addCargo(cargo);
//		 
//	}
}
