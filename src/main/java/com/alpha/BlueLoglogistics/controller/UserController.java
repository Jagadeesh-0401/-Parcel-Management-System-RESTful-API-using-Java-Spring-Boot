//package com.alpha.BlueLoglogistics.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.alpha.BlueLoglogistics.Dto.OrderDTO;
//import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
//import com.alpha.BlueLoglogistics.entity.Orders;
//import com.alpha.BlueLoglogistics.service.OrdersService;
//
//import jakarta.validation.Valid;
//
//@RestController
//@RequestMapping("/user")
//public class UserController {
//	
//	@Autowired
//	private OrdersService orderservice;
//	
//	@PostMapping("/addorder")
//	public ResponseEntity<ResponseStrcture<Orders>> addOrder(@RequestBody @Valid OrderDTO order) {
//		 return orderservice.placeOrder(order);
//	}
//	
//
//	@GetMapping("/findorder/{oid}")
//	public ResponseEntity<ResponseStrcture<Orders>> getOrder(@PathVariable int oid) {
//		return orderservice.getOrder(oid);
//	}
//	
//	@PutMapping("/cancelorder/{oid}")
//	public ResponseEntity<ResponseStrcture<Orders>> cancelOrder(@PathVariable int oid) {
//		 return orderservice.cancelOrder(oid);
//	}
//
//}
