package com.nt.controller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.nt.model.Student;
import com.nt.service.IWishMessageService;

@Controller
@RequestMapping("/wish")
public class WishMessageOperationController {
	@Autowired
	private IWishMessageService service;
	
	@RequestMapping("/")
	public String showHomePage() {
		System.out.println("WishMessageOperationController.showHomePage()");
		return "welcome";
	}
	@RequestMapping("/season")
	public String showWishMessage(Map<String,Object> map) {
		String msg=service.showWishMessage();
		map.put("resultMsg", msg);
		map.put("name","Piku");
		map.put("age",23);
		map.put("nicknames", new String[] {"Gobara","Pikachu","kumpi","Chandra"});
		map.put("friends", List.of("Kubula","Chana","Kuja","Sidharth","Kitu"));
		map.put("phones",Set.of(9668150098L,9861146568L));
		map.put("iddetails",Map.of("aadher",623198561965L,"voterid",456456,"panno",649854));
		Student stud1=new Student(1001,"Piku","Odisha",89.9f);
		map.put("student", stud1);
		Student stud2=new Student(1002,"ramesh","vizag",99.9f);
		Student stud3=new Student(1003,"Suresh","hyd",70.9f);
		Student stud4=new Student(1004,"rajesh","banglore",55.9f);
		map.put("studlist", List.of(stud2,stud3,stud4));
		return "display"; 
	}
	
//	@RequestMapping("/report1")
//	public String showReport1() {
//		System.out.println("WishMessageOperationController.showReport()");
//		return "show_report1";
//	}
//	
//	@RequestMapping("/report2")
//	public String showReport2() {
//		System.out.println("WishMessageOperationController.showReport()");
//		return "show_report2";
//	}
	
	@GetMapping("/report1")
	public String showReport1() {
		System.out.println("WishMessageOperationController.showReport1()");
		return "show_report1";
	} 

}
