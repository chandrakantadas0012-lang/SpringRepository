package com.nt.runner;



import java.util.Arrays;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import com.nt.service.IPoliticianMgmtService;

@Component
public class DateTimeTestRunner implements CommandLineRunner{
	@Autowired
	private IPoliticianMgmtService service;
	@Override
	public void run(String... args) throws Exception {
//		try {
//			Politician politician1=new Politician("Piku",true,"Odisha");
//			politician1.setDob(LocalDate.of(2002, 1, 4));
//			politician1.setTob(LocalTime.of(7, 30, 10));
//			politician1.setDoj(LocalDateTime.of(2025, 07, 9, 12, 45, 30));
//			Politician politician2=new Politician("Modi",true,"Gujurat");
//			politician2.setDob(LocalDate.of(1965, 12,13));
//			politician2.setTob(LocalTime.of(10, 20, 10));
//			politician2.setDoj(LocalDateTime.of(1980, 10,20, 10, 10, 34));
//			String msg1 = service.registerPolitician(politician1);
//			String msg2 =service.registerPolitician(politician2);
//			System.out.println(msg1);
//			System.out.println(msg2);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			service.showAllPoliticians().forEach(System.out::println);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		
//		try {
//			Politician politician = service.showPoliticianById(1);
//			System.out.println(politician);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			String age = service.getPoliticianAgeById(1);
//			System.out.println(age);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
		try {
			service.showAllPoliticiansNameAgeDetails().forEach(row->System.out.println(Arrays.toString(row)));
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
