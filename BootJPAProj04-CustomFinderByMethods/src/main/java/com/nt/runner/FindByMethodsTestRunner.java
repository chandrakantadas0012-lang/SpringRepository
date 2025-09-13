package com.nt.runner;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.Repository.IActorRepository;
//import com.nt.entity.Actor;

@Component
public class FindByMethodsTestRunner implements CommandLineRunner {
	@Autowired
	private IActorRepository actorRepo;
	@Override
	public void run(String... args) throws Exception {
//		List<Actor> list = actorRepo.findByCategoryEquals("hero");
//		list.forEach(System.out::println);
		
//		Iterable<Actor> list = actorRepo.getByCategoryIs("hero");
//		list.forEach(System.out::println);
		
//		actorRepo.readByCategoryIs("hero").forEach(System.out::println);
		
//		actorRepo.findByFeeBetween(1000, 100000).forEach(System.out::println);
		
//		actorRepo.findByAnameStartsWith('P').forEach(System.out::println);
//		actorRepo.findByAnameEndsWith('r').forEach(System.out::println);
//		actorRepo.findByAnameContains("iku").forEach(System.out::println);
//		
//		actorRepo.findByCategoryIn(List.of("hero","Hero")).forEach(System.out::println);
//		actorRepo.findByAnameLikeOrderByAnameAsc("R%").forEach(System.out::println);
//		actorRepo.findByAnameLikeOrderByAnameAsc("P%").forEach(System.out::println);
//		actorRepo.findByAnameLikeOrderByAnameAsc("S%").forEach(System.out::println);
//		actorRepo.findByAnameLikeIgnoreCase("p%").forEach(System.out::println);
		actorRepo.findByAnameInAndFeeBetweenOrderByAnameAsc(List.of("RK Kapoor","Piku"), 10000, 1000000).forEach(System.out::println);
	}

}
