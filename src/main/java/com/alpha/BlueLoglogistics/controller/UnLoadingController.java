package com.alpha.BlueLoglogistics.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.BlueLoglogistics.service.UnLoadingService;

@RestController
public class UnLoadingController {
	@Autowired
	private UnLoadingService unloadingservice;
	
	
}
