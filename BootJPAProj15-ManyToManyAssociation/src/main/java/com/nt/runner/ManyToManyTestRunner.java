 package com.nt.runner;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Faculty;
import com.nt.entity.Student;
import com.nt.service.ICollegeMgmtService;

@Component
public class ManyToManyTestRunner implements CommandLineRunner {
	@Autowired
	private ICollegeMgmtService collegeService;
	
	@Override
	public void run(String... args) throws Exception {
//		try {
//			Faculty f1=new Faculty("raja","hyd","Java");
//			Faculty f2=new Faculty("raja","hyd","Java");
//			
//			Student s1=new Student("Chinna","hyd","MTech");
//			Student s2=new Student("Muna","mumbai","Bsc");
//			Student s3=new Student("Kanna","canada","MCA");
//			
//			f1.getStudents().add(s1);
//			f1.getStudents().add(s2);
//			f2.getStudents().add(s1);
//			f2.getStudents().add(s2);
//			f2.getStudents().add(s3);
//			
//			s1.getFaculties().add(f1);
//			s1.getFaculties().add(f2);
//			s2.getFaculties().add(f1);
//			s2.getFaculties().add(f2);
//			s3.getFaculties().add(f1);
//			s3.getFaculties().add(f2);
//			
//			String msg=collegeService.registerFacultiesAndStudents(Arrays.asList(f1,f2));
//			System.out.println(msg);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			Faculty f1=new Faculty("trilochan","odisha","Java");
//			Faculty f2=new Faculty("yash","bihar","aws");
//			
//			Student s1=new Student("anil","hyd","BTech");
//			Student s2=new Student("sunil","mumbai","MTech");
//			
//			f1.getStudents().add(s1);
//			f1.getStudents().add(s2);
//			f2.getStudents().add(s1);
//			
//			s1.getFaculties().add(f1);
//			s1.getFaculties().add(f2);
//			s2.getFaculties().add(f1);
//			
//			String msg=collegeService.registerStudentsAndFaculties(Arrays.asList(s1,s2));
//			System.out.println(msg);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

//		try {
//			collegeService.showFacultiesAndTheirStudents().forEach(fac->{
//				System.out.println("faculty::"+fac);
//				Set<Student> childs=fac.getStudents();
//				childs.forEach(st->{
//					System.out.println("Student::"+st);
//				});
//				System.out.println("---------------------");
//			});
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
		try {
			String msg = collegeService.removeStudentsFromAFaculty(List.of(1001,1002), 2);
			System.out.println(msg );
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
