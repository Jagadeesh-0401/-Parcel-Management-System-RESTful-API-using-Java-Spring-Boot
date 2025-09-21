package com.alpha.BlueLoglogistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.BlueLoglogistics.entity.Truck;
@Repository
public interface TruckRepository extends JpaRepository<Truck, Integer>{

}
