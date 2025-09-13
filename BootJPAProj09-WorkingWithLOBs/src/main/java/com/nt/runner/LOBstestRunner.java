package com.nt.runner;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.JobSeeker;
import com.nt.service.IJobSeekerMgmtService;

@Component
public class LOBstestRunner implements CommandLineRunner {
	@Autowired
	private IJobSeekerMgmtService service;
	@Override
	public void run(String... args) throws Exception {
		try(Scanner sc=new Scanner(System.in)){
			System.out.println("Enter js Name:");
			String name = sc.next();
			System.out.println("Enter addrs:");
			String addrs = sc.next();
			System.out.println("Enter Qualification:");
			String qlfy = sc.next();
			System.out.println("Enter Expected Salary:");
			double salary = sc.nextDouble();
			System.out.println("Enter Photo File Path");
			String photoPath = sc.next().trim();
			System.out.println("Enter js Name:");
			String resumePath = sc.next().trim();
			byte[] photoContent=null;
			try(FileInputStream fis=new FileInputStream(photoPath);){
				photoContent=fis.readAllBytes();
			} catch (Exception e) {
				e.printStackTrace();
			}
			File file=new File(resumePath);
			int length=(int)file.length();
			char[] resumeContent=new char[length];
			try(FileReader reader=new FileReader(resumePath)){
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			JobSeeker js=new JobSeeker();
			js.setJsname(name);
			js.setAddrs(addrs);
			js.setQlfy(qlfy);
			js.setExpectedsalary(salary);
			js.setPhoto(photoContent);
			js.setResume(resumeContent);
			String msg = service.resisterJobSeeker(js);
			System.out.println(msg);
		} catch (Exception e) {
			 e.printStackTrace();
		}

	}

}
