package com.nt.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class StudentOperationsController {

//	@GetMapping("/data")
//	public String showData(@RequestParam("sno")int no,
//							@RequestParam("sname")String name) {
//		System.out.println("Request param::"+no+" "+name);
//		
//		return "show_report";
//	}

//	@GetMapping("/data")
//	public String showData(@RequestParam int sno,
//							@RequestParam String sname) {
//		System.out.println("Request param::"+sno+" "+sname);
//		
//		return "show_report";
//	}

//	@GetMapping("/data")
//	public String showData(@RequestParam(required=false) Integer sno,
//							@RequestParam String sname,
//							@RequestParam("sadd") String addrs[],
//							@RequestParam("sadd") List<String> listSadd,
//							@RequestParam("sadd") Set<String> setSadd) {
//		System.out.println("Request param::"+sno+" "+sname+"....."+Arrays.toString(addrs)+"..."+listSadd+"..."+setSadd);
//		
//		return "show_report";
//	}

	/*
	 * @GetMapping("/data") public String showData(@RequestParam(required=false)
	 * Integer sno,
	 * 
	 * @RequestParam String sname,
	 * 
	 * @RequestParam String sadd) {
	 * System.out.println("Request param::"+sno+" "+sname+"....."+sadd);
	 * 
	 * return "show_report"; }
	 */
	
	@Autowired
	private ServletContext sc;
	@Autowired
	private ServletConfig cg;
	@GetMapping("/data1")
	public String showData1(HttpServletRequest req,HttpServletResponse res,HttpSession ses) throws IOException {
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		pw.println("Web Application name::"+sc.getContextPath());
		pw.println("<br>Request Path:: "+req.getServletPath());
		pw.println("<br>DS Logical name"+cg.getServletName());
		pw.println("<br>Session ID::"+ses.getId());
		return null;
	}
}
