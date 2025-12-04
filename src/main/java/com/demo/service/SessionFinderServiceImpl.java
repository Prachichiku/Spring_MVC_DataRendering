package com.demo.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

@Service
public class SessionFinderServiceImpl implements SessionFinderService{
@Override
public String findSession() {
	//get System Date
	LocalDate id =LocalDate.now();
	//get current month
	int month= id.getMonthValue();
	//find session
	if(month>=7 && month<=9) 
		return "rainy session";
	else if(month>=3 && month<=6)
		return "summer session";
	else 
		return "winter session";
		
	}
}

