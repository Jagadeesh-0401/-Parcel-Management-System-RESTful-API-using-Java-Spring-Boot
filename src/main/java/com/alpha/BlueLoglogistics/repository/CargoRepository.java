package com.alpha.BlueLoglogistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.BlueLoglogistics.entity.Cargo;
@Repository
public interface CargoRepository extends JpaRepository<Cargo, Integer> {

}
