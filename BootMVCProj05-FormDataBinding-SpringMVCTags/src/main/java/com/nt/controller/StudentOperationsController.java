package com.nt.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.nt.model.Student;


@Controller
public class StudentOperationsController {

	@GetMapping("/")
	public String showHomePage() {
		System.out.println("StudentOperationsController.showHomePage()");
		return "welcome";
	}
	
	@GetMapping("/register")
	public String showStudentRegistrationFormPage(@ModelAttribute("stud") Student st) {
		System.out.println("StudentOperationsController.showStudentRegistrationFormPage()");
		return "student_register";
	}
	
	@PostMapping("/register")
	public String registerStudent(@ModelAttribute("stud")Student st,Map<String , Object> map) {
		System.out.println("StudentOperationsController.registerStudent()");
		System.out.println("Model Class obj data"+st);
		String result=null;
		if(st.getAvg()<35) result="Fail";
		else if(st.getAvg()<50)result="Third class";
		else if(st.getAvg()<60)result="Second class";
		else if(st.getAvg()<90)result="First class";
		else result="First Class with Distintion";
		map.put("resultMsg", result);
		return "display";
	}
}
