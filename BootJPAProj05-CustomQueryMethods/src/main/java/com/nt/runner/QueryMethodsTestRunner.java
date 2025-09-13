package com.nt.runner;

//import java.lang.reflect.Array;
//import java.time.LocalDate;
import java.time.LocalDateTime;
//import java.util.Arrays;
//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//import com.nt.entity.Actor;
import com.nt.repository.IActorRepository;

@Component
public class QueryMethodsTestRunner implements CommandLineRunner {

	@Autowired
	private IActorRepository actorRepo;
	
	@Override
	public void run(String... args) throws Exception {
//		actorRepo.showActorByFee(10000, 1000000).forEach(System.out::println);
//		actorRepo.showActorByCategories("Hero", "Comedian", "Heroine").forEach(System.out::println);
//		actorRepo.showActorDataByCategories("Hero", "Comedian", "Heroine").forEach(row->{
//			for(Object val:row) {
//				System.out.println("val:"+val);
//			}
//			System.out.println();
//		});
//		actorRepo.showActorFeeByCategories("Hero", "Comedian", "Heroine").forEach(System.out::println);
//		System.out.println(actorRepo.fetchActorByName("Piku"));
//		Object obj[] = (Object[])actorRepo.fetchDataActorByName("Piku");
//		System.out.println(Arrays.toString(obj));
//		System.out.println(actorRepo.fetchFeeActorByName("RK singh"));
		
//		System.out.println(actorRepo.getUniqueActorCategoryCount());
//		
//		Object obj[] = (Object[])actorRepo.showActorAggregateData();
//		System.out.println(Arrays.toString(obj));
		
//		int count = actorRepo.updateActorFeeByCategory(10, "Hero", "Comedian");
//		System.out.println(count);
		
//		int count = actorRepo.deleteActorByFeeRange(1.0d,100000.0d);
//		System.out.println(count);
		
		LocalDateTime date = actorRepo.showSysDateTime();
		System.out.println(date);
	}

}
