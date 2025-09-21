package com.alpha.BlueLoglogistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.BlueLoglogistics.entity.Carrier;

@Repository
public interface CarrierRepository extends JpaRepository<Carrier, Integer>{
	

}
