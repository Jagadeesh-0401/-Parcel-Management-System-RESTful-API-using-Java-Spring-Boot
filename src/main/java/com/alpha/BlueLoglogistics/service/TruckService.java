package com.alpha.BlueLoglogistics.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
import com.alpha.BlueLoglogistics.Exception.CarrierWithIdNotFoundException;
import com.alpha.BlueLoglogistics.Exception.TruckWithIdNotFoundException;
import com.alpha.BlueLoglogistics.entity.Carrier;
import com.alpha.BlueLoglogistics.entity.Truck;
import com.alpha.BlueLoglogistics.repository.CarrierRepository;
import com.alpha.BlueLoglogistics.repository.TruckRepository;

@Service
public class TruckService {
	@Autowired
	private TruckRepository truckrepository;
	
	@Autowired
	private CarrierRepository carrierrepository;
	
	ResponseStrcture<Truck> rstruck=new ResponseStrcture<Truck>();

	public ResponseEntity<ResponseStrcture<Truck>> saveTruck(Truck t) {
		truckrepository.save(t);
		rstruck.setStatuscode(HttpStatus.OK.value());
		rstruck.setMeassage("Truck Saved");
		rstruck.setData(t);
		
		return new ResponseEntity<ResponseStrcture<Truck>>(rstruck, HttpStatus.OK);
		
	}

	public ResponseEntity<ResponseStrcture<Truck>> getTruck(int id) {
		Truck t=truckrepository.findById(id).orElseThrow(()-> new TruckWithIdNotFoundException("Truck with id"+id+"Not Found"));
		rstruck.setStatuscode(HttpStatus.NOT_FOUND.value());
		rstruck.setMeassage("Truck Found");
		rstruck.setData(t);
		
		return new ResponseEntity<ResponseStrcture<Truck>>(rstruck, HttpStatus.NOT_FOUND);
		
	}

	public ResponseEntity<ResponseStrcture<Truck>> deleteTruck(int id) {
		Truck t=truckrepository.findById(id).orElseThrow(()-> new TruckWithIdNotFoundException("Truck with id"+id+"Not Found"));
		truckrepository.delete(t);
		rstruck.setStatuscode(HttpStatus.NOT_FOUND.value());
		rstruck.setMeassage("Truck Deleted Succfully");
		rstruck.setData(t);
		
		return new ResponseEntity<ResponseStrcture<Truck>>(rstruck, HttpStatus.NOT_FOUND);
		
	}

	public ResponseEntity<ResponseStrcture<Truck>> updateTruck(int tid, int cid) {
	Truck truck=truckrepository.findById(tid).orElseThrow(()->new TruckWithIdNotFoundException("Truck Not Found"));
	Carrier carrier=carrierrepository.findById(cid).orElseThrow(()->new CarrierWithIdNotFoundException("Carrier not Found"));
	truck.setCarrier(carrier);
	truckrepository.save(truck);
	
	rstruck.setStatuscode(HttpStatus.OK.value());
	rstruck.setMeassage("Truck Upadted");
	rstruck.setData(truck);
	
	return new ResponseEntity<ResponseStrcture<Truck>>(rstruck, HttpStatus.OK);
	
		
	}

	
}
