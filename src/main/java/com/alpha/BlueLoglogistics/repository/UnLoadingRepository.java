package com.alpha.BlueLoglogistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.BlueLoglogistics.entity.UnLoading;

@Repository
public interface UnLoadingRepository extends JpaRepository<UnLoading, Integer> {

}
