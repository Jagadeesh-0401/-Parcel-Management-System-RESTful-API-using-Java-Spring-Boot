package com.alpha.BlueLoglogistics.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.BlueLoglogistics.entity.Orders;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Integer>{
	
	List<Orders> findByStatus(String status);

}
