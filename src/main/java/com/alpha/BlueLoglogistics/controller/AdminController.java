//package com.alpha.BlueLoglogistics.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
//import com.alpha.BlueLoglogistics.Dto.ToUpdateLoading;
//import com.alpha.BlueLoglogistics.Dto.ToUpdateUnLoading;
//import com.alpha.BlueLoglogistics.entity.Address;
//import com.alpha.BlueLoglogistics.entity.Carrier;
//import com.alpha.BlueLoglogistics.entity.Driver;
//import com.alpha.BlueLoglogistics.entity.Orders;
//import com.alpha.BlueLoglogistics.entity.Truck;
//import com.alpha.BlueLoglogistics.service.AddressService;
//import com.alpha.BlueLoglogistics.service.CarrierService;
//import com.alpha.BlueLoglogistics.service.DriverService;
//import com.alpha.BlueLoglogistics.service.OrdersService;
//import com.alpha.BlueLoglogistics.service.TruckService;
//
//import jakarta.validation.Valid;
//
//@RestController
//@RequestMapping("/admin")
//public class AdminController {
//	
//	@Autowired
//	private AddressService addresservice;
//	@Autowired
//	private OrdersService orderservice;
//	
//	@Autowired
//	private DriverService driverService;
//	
//	@PostMapping("/addaddress")
//	public ResponseEntity<ResponseStrcture<Address>> addAddress(@RequestBody @Valid Address a) {
//		 return addresservice.saveAddress(a);
//	}
//	
//	@GetMapping("/findaddress/{id}")
//	public ResponseEntity<ResponseStrcture<Address>> getAddress(@PathVariable int id) {
//		 return addresservice.findAddress(id);
//	}
//	
//	@DeleteMapping("/deleteaddress")
//	public ResponseEntity<ResponseStrcture<Address>> removeAddress(@PathVariable int id) {
//		 return addresservice.deleteAddress(id);
//	}
//	@Autowired
//	private CarrierService carrierService;
//	
//	@PostMapping("/addcarrier")
//	public ResponseEntity<ResponseStrcture<Carrier>> addCarrier( @RequestBody @Valid Carrier c) {
//		 return carrierService.saveCarrier(c);
//	}
//	
//	@GetMapping("/findcarrier/{id}")
//	public ResponseEntity<ResponseStrcture<Carrier>> findCarrier(@PathVariable int id) {
//		 return carrierService.getCarrier(id);
//	}
//	
//	@DeleteMapping("/deletecarrier/{id}")
//	public ResponseEntity<ResponseStrcture<Carrier>> removeCarrier(@PathVariable int id) {
//		 return carrierService.deleteCarrier(id);
//	}
//	
//
//	@PostMapping("/adddriver")
//	public ResponseEntity<ResponseStrcture<Driver>> addDriver(@RequestBody @Valid Driver d) {
//		 return driverService.saveDriver(d);
//	}
//	
//	@GetMapping("/finddriver/{id}")
//	public ResponseEntity<ResponseStrcture<Driver>> findDriver(@PathVariable int id) {
//		 return driverService.getDriver(id);
//	}
//	
//	@DeleteMapping("/deletedriver/{id}")
//	public ResponseEntity<ResponseStrcture<Driver>> removeDriver(@PathVariable int id) {
//		 return driverService.deleteDriver(id);
//	}
//	
//	@PutMapping("/updatedriver/{did}/assigntruck/{tid}/assigncarrier/{cid}")
//	public ResponseEntity<ResponseStrcture<Driver>> updateDriver(@PathVariable int did,@PathVariable int tid,@PathVariable int cid) {
//		 return driverService.modifyDriver(did,tid,cid);
//	}
//	
//
//	@PutMapping("/updateorder/{oid}/assigncarrier/{tid}")
//	public ResponseEntity<ResponseStrcture<Orders>> updateOrder(@PathVariable int oid,@PathVariable int tid) {
//		 return orderservice.modifyOrder(oid,tid);
//	}
//	
//	@PutMapping("/updateorder/{oid}/updateloading")
//	public ResponseEntity<ResponseStrcture<Orders>> updateLoading(@PathVariable int oid,@RequestBody @Valid ToUpdateLoading updateloading) {
//		return orderservice.updateLoading(oid,updateloading);
//	}
//	
//	@PutMapping("updateorder/{oid}/updateunloading")
//	public ResponseEntity<ResponseStrcture<Orders>> updateUnLoading(@PathVariable int oid,@RequestBody @Valid ToUpdateUnLoading updateunloading) {
//		return orderservice.updateUnLoading(oid,updateunloading);
//	}
//	
//
//	@GetMapping("/getallcancelledoreders")
//	public ResponseEntity<ResponseStrcture<List<Orders>>> getAllcancelledorders() {
//		return orderservice.getAllCancelledOrders();
//	}
//	
//	@Autowired
//	private TruckService truckService;
//	
//	@PostMapping("/addtruck")
//	public ResponseEntity<ResponseStrcture<Truck>> addTruck(@RequestBody @Valid Truck t) {
//		 return truckService.saveTruck(t);
//	}
//	
//	@GetMapping("/findtruck/{id}")
//	public ResponseEntity<ResponseStrcture<Truck>> findTruck(@PathVariable int id) {
//		return truckService.getTruck(id);
//	}
//	
//	
//	@DeleteMapping("/deletetruck/{id}")
//	public ResponseEntity<ResponseStrcture<Truck>> removeTruck(@PathVariable int id) {
//		 return truckService.deleteTruck(id);
//	}
//	
//	@PutMapping("/updatetruck/{tid}/assigncarrier/{cid}")
//    public ResponseEntity<ResponseStrcture<Truck>> updateTruck(@PathVariable int tid,@PathVariable int cid) {
//		 return truckService.updateTruck(tid,cid);
//	}
//
//}
