package com.alpha.BlueLoglogistics.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.alpha.BlueLoglogistics.Dto.ResponseStrcture;
import com.alpha.BlueLoglogistics.entity.Address;
import com.alpha.BlueLoglogistics.entity.Cargo;
import com.alpha.BlueLoglogistics.entity.Carrier;
import com.alpha.BlueLoglogistics.entity.Driver;
import com.alpha.BlueLoglogistics.entity.Loading;
import com.alpha.BlueLoglogistics.entity.Orders;
import com.alpha.BlueLoglogistics.entity.Truck;
import com.alpha.BlueLoglogistics.entity.UnLoading;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(DriverWithIdNotFoundException.class)
	public ResponseEntity<ResponseStrcture<Driver>> handleDriverWithIdNotFoundException(){
	ResponseStrcture<Driver> rs= new ResponseStrcture<Driver>();
	rs.setStatuscode(HttpStatus.NOT_FOUND.value());
	rs.setMeassage("Driver Not Found");
	rs.setData(null);
	
	return new ResponseEntity<ResponseStrcture<Driver>>(rs,HttpStatus.NOT_FOUND);
	}
	
	
		@ExceptionHandler(CarrierWithIdNotFoundException.class)
		public ResponseEntity<ResponseStrcture<Carrier>> handleCarrierWithIdNotFoundException(){
		ResponseStrcture<Carrier> rs= new ResponseStrcture<Carrier>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMeassage("Driver Not Found");
		rs.setData(null);
		
		return new ResponseEntity<ResponseStrcture<Carrier>>(rs,HttpStatus.NOT_FOUND);
		}
		
		

		@ExceptionHandler(TruckWithIdNotFoundException.class)
		public ResponseEntity<ResponseStrcture<Truck>> handleTruckWithIdNotFoundException(){
		ResponseStrcture<Truck> rs= new ResponseStrcture<Truck>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMeassage("Driver Not Found");
		rs.setData(null);
		
		return new ResponseEntity<ResponseStrcture<Truck>>(rs,HttpStatus.NOT_FOUND);
		}
		
		@ExceptionHandler(AddressWithIdNotFoundException.class)
		public ResponseEntity<ResponseStrcture<Address>> handleAddressWithIdNotFoundException() {
			ResponseStrcture<Address> rs= new ResponseStrcture<Address>();
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMeassage("Address Not Found");
			rs.setData(null);
			
			return new ResponseEntity<ResponseStrcture<Address>>(rs,HttpStatus.NOT_FOUND);
			
		}
		
		@ExceptionHandler(CargoWithIdNotFoundException.class)
		public ResponseEntity<ResponseStrcture<Cargo>> handleCargoWithIdNotFoundException() {
			ResponseStrcture<Cargo> rs= new ResponseStrcture<Cargo>();
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMeassage("Cargo Not Found");
			rs.setData(null);
			
			return new ResponseEntity<ResponseStrcture<Cargo>>(rs,HttpStatus.NOT_FOUND);
			
		}
		
		@ExceptionHandler(LoadingWithIdNotFoundException.class)
		public ResponseEntity<ResponseStrcture<Loading>> handleLoadingWithIdNotFoundException() {
			ResponseStrcture<Loading> rs= new ResponseStrcture<Loading>();
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMeassage("LoadingAddress Not Found");
			rs.setData(null);
			
			return new ResponseEntity<ResponseStrcture<Loading>>(rs,HttpStatus.NOT_FOUND);
			
		}
		
		@ExceptionHandler(UnLoadingWithIdNotFoundException.class)
		public ResponseEntity<ResponseStrcture<UnLoading>> handleUnLoadingWithIdNotFoundException() {
			ResponseStrcture<UnLoading> rs= new ResponseStrcture<UnLoading>();
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMeassage("UnLoadindAddress Not Found");
			rs.setData(null);
			
			return new ResponseEntity<ResponseStrcture<UnLoading>>(rs,HttpStatus.NOT_FOUND);
			
		}
		
		@ExceptionHandler(OrderWithIdNotFoundException.class)
		public ResponseEntity<ResponseStrcture<Orders>> handleOrderWithIdNotFoundException() {
			ResponseStrcture<Orders> rs= new ResponseStrcture<Orders>();
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMeassage("Order Not Found");
			rs.setData(null);
			
			return new ResponseEntity<ResponseStrcture<Orders>>(rs,HttpStatus.NOT_FOUND);
			
		}
		
		@ExceptionHandler(TruckCapacityOverloadedException.class)
		public ResponseEntity<ResponseStrcture<Truck>> handleTruckCapacityOverLoadedException() {
			ResponseStrcture<Truck> rs= new ResponseStrcture<Truck>();
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMeassage("Truck Capacity Exceeds");
			rs.setData(null);
			
			return new ResponseEntity<ResponseStrcture<Truck>>(rs,HttpStatus.NOT_FOUND);
			
		}
		
		@ExceptionHandler(OrderCannotBeDeletedException.class)
		public ResponseEntity<ResponseStrcture<Orders>> handleOrderCannotBeDeletedException() {
			ResponseStrcture<Orders> rs= new ResponseStrcture<Orders>();
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMeassage("Truck Capacity Exceeds");
			rs.setData(null);
			
			return new ResponseEntity<ResponseStrcture<Orders>>(rs,HttpStatus.NOT_FOUND);
			
		}
		
		
		@ExceptionHandler(MethodArgumentNotValidException.class)
		public ResponseEntity<ResponseStrcture<Orders>> handleMethodArgumentNotValidException() {
			ResponseStrcture<Orders> rs= new ResponseStrcture<Orders>();
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMeassage("Invalid Argument Details");
			rs.setData(null);
			
			return new ResponseEntity<ResponseStrcture<Orders>>(rs,HttpStatus.NOT_ACCEPTABLE);
			
		}
		
		
}


