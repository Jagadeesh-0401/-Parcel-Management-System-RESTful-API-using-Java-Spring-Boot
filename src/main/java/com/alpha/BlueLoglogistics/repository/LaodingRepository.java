package com.alpha.BlueLoglogistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.BlueLoglogistics.entity.Loading;

@Repository
public interface LaodingRepository extends JpaRepository<Loading, Integer> {

}
