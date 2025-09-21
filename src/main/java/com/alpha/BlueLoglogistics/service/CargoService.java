package com.alpha.BlueLoglogistics.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
import com.alpha.BlueLoglogistics.entity.Cargo;
import com.alpha.BlueLoglogistics.repository.CargoRepository;

@Service
public class CargoService {
//	@Autowired
//	private CargoRepository cargorepository;
//	
//	ResponseStrcture<Cargo> rscargo=new ResponseStrcture<Cargo>();
//	
//	
//	public ResponseEntity<ResponseStrcture<Cargo>> addCargo(Cargo cargo) {
//		cargorepository.save(cargo);
//		rscargo.setStatuscode(HttpStatus.OK.value());
//		rscargo.setMeassage("Cargo Saved");
//		rscargo.setData(cargo);
//		
//		return new ResponseEntity<ResponseStrcture<Cargo>>(rscargo, HttpStatus.OK);
//	}
}
