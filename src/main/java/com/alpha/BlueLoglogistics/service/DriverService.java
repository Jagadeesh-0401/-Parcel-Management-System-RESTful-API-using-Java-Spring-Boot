package com.alpha.BlueLoglogistics.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
import com.alpha.BlueLoglogistics.Exception.CarrierWithIdNotFoundException;
import com.alpha.BlueLoglogistics.Exception.DriverWithIdNotFoundException;
import com.alpha.BlueLoglogistics.Exception.TruckWithIdNotFoundException;
import com.alpha.BlueLoglogistics.entity.Carrier;
import com.alpha.BlueLoglogistics.entity.Driver;
import com.alpha.BlueLoglogistics.entity.Truck;
import com.alpha.BlueLoglogistics.repository.CarrierRepository;
import com.alpha.BlueLoglogistics.repository.DriverRepository;
import com.alpha.BlueLoglogistics.repository.TruckRepository;

@Service
public class DriverService {
	@Autowired
	private DriverRepository driverrepository;
	
	@Autowired
	private TruckRepository truckrepository;
	
	@Autowired
	private CarrierRepository carrierrepository;
	
	
	ResponseStrcture<Driver> rsdriver=new ResponseStrcture<Driver>();

	public ResponseEntity<ResponseStrcture<Driver>> saveDriver(Driver d) {
		driverrepository.save(d);
		rsdriver.setStatuscode(HttpStatus.OK.value());
		rsdriver.setMeassage("Driver Saved");
		rsdriver.setData(d);
		
		return new ResponseEntity<ResponseStrcture<Driver>>(rsdriver, HttpStatus.OK);
		
	}

	public ResponseEntity<ResponseStrcture<Driver>> getDriver(int id) {
		Driver d=driverrepository.findById(id).orElseThrow(()->new DriverWithIdNotFoundException("Driver With"+id+"not found"));
		rsdriver.setStatuscode(HttpStatus.NOT_FOUND.value());
		rsdriver.setMeassage("Driver with"+id+" Not found");
		rsdriver.setData(d);
		
		return new ResponseEntity<ResponseStrcture<Driver>>(rsdriver, HttpStatus.NOT_FOUND);
		
	}

	public ResponseEntity<ResponseStrcture<Driver>> deleteDriver(int id) {
		Driver d=driverrepository.findById(id).orElseThrow(()->new DriverWithIdNotFoundException("Driver With id"+id+"Not Found"));
		driverrepository.delete(d);
		rsdriver.setStatuscode(HttpStatus.OK.value());
		rsdriver.setMeassage("Driver with id"+id+"Not Found");
		rsdriver.setData(d);
		
		return new ResponseEntity<ResponseStrcture<Driver>>(rsdriver,HttpStatus.NOT_FOUND);
		
	}

	public ResponseEntity<ResponseStrcture<Driver>> modifyDriver(int did, int tid, int cid) {
		Truck truck=truckrepository.findById(tid).orElseThrow(()->new TruckWithIdNotFoundException("Truck with id not found"));
		Driver driver=driverrepository.findById(did).orElseThrow(()->new DriverWithIdNotFoundException("Driver Not Found"));
		 Carrier carrier=carrierrepository.findById(cid).orElseThrow(()->new CarrierWithIdNotFoundException("Carrier not found"));
		 driver.setCarrier(carrier);
		 driver.setTruck(truck);
		 
		 driverrepository.save(driver);
		 
		 rsdriver.setStatuscode(HttpStatus.OK.value());
		 rsdriver.setMeassage("Driver Updated");
		 rsdriver.setData(driver);
		 
		 return  new ResponseEntity<ResponseStrcture<Driver>>(rsdriver,HttpStatus.OK); 
		
		
	}

	
}
