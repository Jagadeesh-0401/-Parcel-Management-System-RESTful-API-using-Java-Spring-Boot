package com.alpha.BlueLoglogistics.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.BlueLoglogistics.Dto.OrderDTO;
import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
import com.alpha.BlueLoglogistics.Dto.ToUpdateLoading;
import com.alpha.BlueLoglogistics.Dto.ToUpdateUnLoading;
import com.alpha.BlueLoglogistics.entity.Orders;
import com.alpha.BlueLoglogistics.service.OrdersService;

import jakarta.validation.Valid;


@RestController
public class OrdersController {
	@Autowired
	private OrdersService orderservice;
	
	@PostMapping("/addorder")
	public ResponseEntity<ResponseStrcture<Orders>> addOrder(@RequestBody @Valid OrderDTO order) {
		 return orderservice.placeOrder(order);
	}
	
	@PutMapping("/updateorder/{oid}/assigncarrier/{tid}")
	public ResponseEntity<ResponseStrcture<Orders>> updateOrder(@PathVariable int oid,@PathVariable int tid) {
		 return orderservice.modifyOrder(oid,tid);
	}
	
	@PutMapping("/updateorder/{oid}/updateloading")
	public ResponseEntity<ResponseStrcture<Orders>> updateLoading(@PathVariable int oid,@RequestBody @Valid ToUpdateLoading updateloading) {
		return orderservice.updateLoading(oid,updateloading);
	}
	
	@PutMapping("updateorder/{oid}/updateunloading")
	public ResponseEntity<ResponseStrcture<Orders>> updateUnLoading(@PathVariable int oid,@RequestBody @Valid ToUpdateUnLoading updateunloading) {
		return orderservice.updateUnLoading(oid,updateunloading);
	}
	
	@GetMapping("/findorder/{oid}")
	public ResponseEntity<ResponseStrcture<Orders>> getOrder(@PathVariable int oid) {
		return orderservice.getOrder(oid);
	}
	
	@PutMapping("/cancelorder/{oid}")
	public ResponseEntity<ResponseStrcture<Orders>> cancelOrder(@PathVariable int oid) {
		 return orderservice.cancelOrder(oid);
	}
	
	@GetMapping("/getallcancelledoreders")
	public ResponseEntity<ResponseStrcture<List<Orders>>> getAllcancelledorders() {
		return orderservice.getAllCancelledOrders();
	}
}
