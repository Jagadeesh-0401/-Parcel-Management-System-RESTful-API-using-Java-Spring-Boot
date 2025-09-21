package com.alpha.BlueLoglogistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.BlueLoglogistics.entity.Driver;
@Repository
public interface DriverRepository extends JpaRepository<Driver, Integer>{

}
