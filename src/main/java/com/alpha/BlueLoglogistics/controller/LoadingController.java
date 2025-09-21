package com.alpha.BlueLoglogistics.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.BlueLoglogistics.entity.Loading;
import com.alpha.BlueLoglogistics.service.LoadingService;

@RestController
public class LoadingController {

	@Autowired
	private LoadingService loadingservice;
	
	
}
