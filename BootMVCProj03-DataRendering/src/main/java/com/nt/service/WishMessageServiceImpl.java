package com.nt.service;

import java.time.LocalTime;

import org.springframework.stereotype.Service;

@Service
public class WishMessageServiceImpl implements IWishMessageService{
	
	
	@Override
	public String showWishMessage() {
		LocalTime time=LocalTime.now();
		int hour=time.getHour();
		if(hour<12) {
			return "GoodMorning";
		}
		else if(hour<16) {
			return "Good AfterNoon";
		}
		else if(hour<20) {
			return "Good Evening";
		}
		else {
			return "Good Night";
		}
	}

}
