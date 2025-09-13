package com.nt.interceptors;

import java.time.LocalTime;

import org.hibernate.annotations.Comment;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class TimeCheckInterceptor implements HandlerInterceptor {
	
	@Override
	public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler)
			throws Exception {
		System.out.println("TimeCheckInterceptor.preHandle()");
		if(!req.getServletPath().equalsIgnoreCase("/")) {
			LocalTime time=LocalTime.now();
			int hour=time.getHour();
			if(hour<9 ||hour>17) {
				RequestDispatcher rd=req.getRequestDispatcher("/timeout.jsp");
				rd.forward(req, res);
				return false;
			}
		}
		return true;
	}
	
}
