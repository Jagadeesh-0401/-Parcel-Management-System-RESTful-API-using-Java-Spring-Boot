package com.alpha.BlueLoglogistics.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.BlueLoglogistics.Dto.OrderDTO;
import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
import com.alpha.BlueLoglogistics.Dto.ToUpdateLoading;
import com.alpha.BlueLoglogistics.Dto.ToUpdateUnLoading;
import com.alpha.BlueLoglogistics.Exception.AddressWithIdNotFoundException;
import com.alpha.BlueLoglogistics.Exception.OrderCannotBeDeletedException;
import com.alpha.BlueLoglogistics.Exception.OrderWithIdNotFoundException;
import com.alpha.BlueLoglogistics.Exception.TruckCapacityOverloadedException;
import com.alpha.BlueLoglogistics.Exception.TruckWithIdNotFoundException;
import com.alpha.BlueLoglogistics.entity.Address;
import com.alpha.BlueLoglogistics.entity.Cargo;
import com.alpha.BlueLoglogistics.entity.Loading;
import com.alpha.BlueLoglogistics.entity.Orders;
import com.alpha.BlueLoglogistics.entity.Truck;
import com.alpha.BlueLoglogistics.entity.UnLoading;
import com.alpha.BlueLoglogistics.repository.AddressRepository;
import com.alpha.BlueLoglogistics.repository.CargoRepository;
import com.alpha.BlueLoglogistics.repository.LaodingRepository;
import com.alpha.BlueLoglogistics.repository.OrdersRepository;
import com.alpha.BlueLoglogistics.repository.TruckRepository;
import com.alpha.BlueLoglogistics.repository.UnLoadingRepository;


@Service
public class OrdersService {

	@Autowired
	private OrdersRepository ordersrepository;

	@Autowired
	private AddressRepository addressrepo;
	
	@Autowired
	private TruckRepository truckrepository;
	
	@Autowired
	private CargoRepository cargorepo;
	
	@Autowired
	private LaodingRepository loadrepo;
	
	@Autowired
	private UnLoadingRepository unloadrepo;
	
	ResponseStrcture<Orders> rsorders=new ResponseStrcture<Orders>();
	
  //placeOrder
	public ResponseEntity<ResponseStrcture<Orders>> placeOrder(OrderDTO orderdto) {

		Orders order = new Orders();
		order.setId(orderdto.getId());
		order.setOrderdate(orderdto.getOrderdate());

		int cost = 100 * (orderdto.getCargoweight()*orderdto.getCargocount());
		order.setCost(cost);

		order.setStatus("placed");

		Cargo cargo = new Cargo();
		cargo.setId(orderdto.getCargoid());
		cargo.setName(orderdto.getCargoname());
		cargo.setWeight(orderdto.getCargoweight());
		cargo.setCount(orderdto.getCargocount());
		cargo.setDescription(orderdto.getCargodescription());

		cargorepo.save(cargo);
		order.setCargo(cargo);

		Loading loading = new Loading();
		Address loadaddress = addressrepo.findById(orderdto.getLoadingaddid())
				.orElseThrow(() -> new AddressWithIdNotFoundException("Address not found"));
		loading.setAddress(loadaddress);
		loadrepo.save(loading);
		order.setLoading(loading);
		

		UnLoading unloading = new UnLoading();
		Address unloadaddress = addressrepo.findById(orderdto.getUnloadingaddid())
				.orElseThrow(() -> new AddressWithIdNotFoundException("Address not found"));
		unloading.setAddress(unloadaddress);
		unloadrepo.save(unloading);
		order.setUnloading(unloading);
		
		rsorders.setStatuscode(HttpStatus.OK.value());
		rsorders.setMeassage("Orders saved");
		rsorders.setData(order);

		ordersrepository.save(order);
		
		return new ResponseEntity<ResponseStrcture<Orders>>(rsorders, HttpStatus.OK);

	}
 
   //Modify Order
	public ResponseEntity<ResponseStrcture<Orders>> modifyOrder(int oid, int tid) {
		Orders order=ordersrepository.findById(oid).orElseThrow(()->new OrderWithIdNotFoundException("Order Not Found"));
		Truck truck=truckrepository.findById(tid).orElseThrow(()-> new TruckWithIdNotFoundException("Truck Not Found"));
        
		int truckcapacity=truck.getCapacity();
		int orderweight=order.getCargo().getWeight()*order.getCargo().getCount();

		if(truckcapacity >= orderweight) {
			truck.setCapacity(truck.getCapacity()-orderweight);
			if(truckcapacity <= 10) {
				truck.setStatus("Truck OverLoaded");
			}
			truckrepository.save(truck);

           order.setCarrier(truck.getCarrier());
			ordersrepository.save(order);
		}
		else {
			throw new TruckCapacityOverloadedException("Truck Capacity OverLoaded");
		}
		
		rsorders.setStatuscode(HttpStatus.OK.value());
		rsorders.setMeassage("Order Upadted");
		rsorders.setData(order);
		return new ResponseEntity<ResponseStrcture<Orders>>(rsorders, HttpStatus.OK);
		
	}

   //updateLoading
	public ResponseEntity<ResponseStrcture<Orders>> updateLoading(int oid,ToUpdateLoading updateloading) {
		Orders order=ordersrepository.findById(oid).orElseThrow(()->new OrderWithIdNotFoundException("Order Not Found"));
		if(order.getCarrier()!=null) {
		order.getLoading().setDate(updateloading.getDate());
		order.getLoading().setTime(updateloading.getTime());
		order.setStatus("Pending");
		ordersrepository.save(order);
		}
		rsorders.setStatuscode(HttpStatus.OK.value());
		rsorders.setMeassage("Order Loading Updated");
		rsorders.setData(order);
		return new ResponseEntity<ResponseStrcture<Orders>>(rsorders, HttpStatus.OK);
		}
 
   //updateUnLoading
	public ResponseEntity<ResponseStrcture<Orders>> updateUnLoading(int oid,ToUpdateUnLoading updateunloading) {
		Orders order=ordersrepository.findById(oid).orElseThrow(()->new OrderWithIdNotFoundException("Order Not Found"));
		if(order.getCarrier()!=null) {
			order.getUnloading().setDate(updateunloading.getDate());
			order.getUnloading().setTime(updateunloading.getTime());
			ordersrepository.save(order);
		}			
			rsorders.setStatuscode(HttpStatus.OK.value());
			rsorders.setMeassage("Order UnLoading Updated");
			rsorders.setData(order);
			return new ResponseEntity<ResponseStrcture<Orders>>(rsorders, HttpStatus.OK);
	}

    //Get Order Details
	public ResponseEntity<ResponseStrcture<Orders>> getOrder(int oid) {
		Orders order=ordersrepository.findById(oid).orElseThrow(()->new OrderWithIdNotFoundException("Order Not Found"));
		rsorders.setStatuscode(HttpStatus.OK.value());
		rsorders.setMeassage("Order Got Suuccesfully");
		rsorders.setData(order);
		return new ResponseEntity<ResponseStrcture<Orders>>(rsorders, HttpStatus.OK);
		
	}
     //Cancel Order
	public ResponseEntity<ResponseStrcture<Orders>> cancelOrder(int oid) {
		Orders order=ordersrepository.findById(oid).orElseThrow(()->new OrderCannotBeDeletedException("Order Cannot be deleted"));
		if(order.getStatus().contains("placed")) {
			order.setStatus("Cancelled");
			ordersrepository.save(order);
		}
		rsorders.setStatuscode(HttpStatus.OK.value());
		rsorders.setMeassage("Order Got Suuccesfully Deleted");
		rsorders.setData(order);
		return new ResponseEntity<ResponseStrcture<Orders>>(rsorders, HttpStatus.OK);
		
	}

   //get All Cancel Orders
	public ResponseEntity<ResponseStrcture<List<Orders>>> getAllCancelledOrders() {
		ResponseStrcture<List<Orders>> rs=new ResponseStrcture<List<Orders>>();
		List<Orders> orderslist=ordersrepository.findByStatus("Cancelled");
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMeassage("List Of Cancelled Orders Got Suuccesfully");
		rs.setData(orderslist);
		return new ResponseEntity<ResponseStrcture<List<Orders>>>(rs, HttpStatus.OK);
		
	}


	
}
