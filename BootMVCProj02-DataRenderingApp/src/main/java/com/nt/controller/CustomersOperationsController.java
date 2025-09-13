package com.nt.controller;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.support.BindingAwareModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;



@Controller
public class CustomersOperationsController {
//	@RequestMapping("/")
//	public String showHomePage(BindingAwareModelMap map) {
//		System.out.println("CustomersOperationsController.showHomePage()");
//		map.addAttribute("sysDate", new Date());
//		map.addAttribute("age", new Random().nextInt(40));
//		return "welcome";
//	}



//	@RequestMapping("/")
//	public String showHomePage(Map<String, Object> map) {
//		System.out.println("CustomersOperationsController.showHomePage()");
//		map.put("sysDate", new Date());
//		map.put("age", new Random().nextInt(40));
//		return "welcome";
//	}


//	@RequestMapping("/")
//	public String showHomePage(Model model) {
//		System.out.println("CustomersOperationsController.showHomePage()");
//		model.addAttribute("sysDate", new Date());
//		model.addAttribute("age", new Random().nextInt(40));
//		return "welcome";
//	}
//}


//	@RequestMapping("/home")
//	public void showHomePage(Model model) {
//		System.out.println("CustomersOperationsController.showHomePage()");
//		model.addAttribute("sysDate", new Date());
//		model.addAttribute("age", new Random().nextInt(40));
////		return "welcome";
//	}
//}


//	@RequestMapping("/home")
//	public Map<String, Object> showHomePage() {
//		System.out.println("CustomersOperationsController.showHomePage()");
//		Map<String, Object> map=new HashMap<String, Object>();
//		map.put("sysDate", new Date());
//		map.put("age", new Random().nextInt(40));
//		return map;
//	}
//}


//	@RequestMapping("/home")
//	public Model showHomePage() {
//		System.out.println("CustomersOperationsController.showHomePage()");
//		Model model=new BindingAwareModelMap();
//		model.addAttribute("sysDate", new Date());
//		model.addAttribute("age", new Random().nextInt(40));
//		return model;
//	}
//}


//	@RequestMapping("/home")
//	public ModelAndView showHomePage() {
//		System.out.println("CustomersOperationsController.showHomePage()");
//		ModelAndView mav=new ModelAndView();
//		mav.addObject("sysDate", new Date());
//		mav.addObject("age", new Random().nextInt(40));
//		mav.setViewName("welcome");
//		return mav;
//	}


//	@RequestMapping("/")
//	public String showHomePage(Map<String, Object> map) {
//		System.out.println("CustomersOperationsController.showHomePage()");
//		map.put("sysDate", new Date());
//		map.put("age", new Random().nextInt(40));
//		return "redirect:report?sno=101&sname=raja ";
//	}
//	
//	
//	@RequestMapping("/report")
//	public String showReport() {
//		System.out.println("CustomersOperationsController.showReport()");
//		return "show_report";
//	}

	@Autowired
	private ServletContext sc;
	@Autowired
	private ServletConfig sg;
	
	@RequestMapping("/")
	public String showHomePage(Map<String, Object> map,HttpServletRequest req,HttpServletResponse res,HttpSession ses) {
		System.out.println("CustomersOperationsController.showHomePage()");
		System.out.println("Request Object class Name::"+req.getClass()+" res obj class name::"+res.getClass());
		System.out.println("Session id::"+ses.getId());
		System.out.println("Web Application name::"+sc.getContextPath()+" Servlet logical name::"+sg.getServletName());
		map.put("sysDate", new Date());
		map.put("age", new Random().nextInt(40));
		return "welcome";
	}



}
