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
import com.alpha.BlueLoglogistics.entity.Truck;
import com.alpha.BlueLoglogistics.service.TruckService;

import jakarta.validation.Valid;

@RestController
public class TruckController {
	@Autowired
	private TruckService truckService;
	
	@PostMapping("/addtruck")
	public ResponseEntity<ResponseStrcture<Truck>> addTruck(@RequestBody @Valid Truck t) {
		 return truckService.saveTruck(t);
	}
	
	@GetMapping("/findtruck/{id}")
	public ResponseEntity<ResponseStrcture<Truck>> findTruck(@PathVariable int id) {
		return truckService.getTruck(id);
	}
	
	
	@DeleteMapping("/deletetruck/{id}")
	public ResponseEntity<ResponseStrcture<Truck>> removeTruck(@PathVariable int id) {
		 return truckService.deleteTruck(id);
	}
	
	@PutMapping("/updatetruck/{tid}/assigncarrier/{cid}")
    public ResponseEntity<ResponseStrcture<Truck>> updateTruck(@PathVariable int tid,@PathVariable int cid) {
		 return truckService.updateTruck(tid,cid);
	}
}
