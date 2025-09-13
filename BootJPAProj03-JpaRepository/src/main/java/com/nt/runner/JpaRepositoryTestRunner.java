package com.nt.runner;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Actor;
import com.nt.service.IActorMgmtService;

@Component
public class JpaRepositoryTestRunner implements CommandLineRunner {
	@Autowired
	private IActorMgmtService actorservice;
	@Override
	public void run(String... args) throws Exception {
//		try {
//			String msg = actorservice.removeActorByIdsInBatch(List.of(1002,103,954));
//			System.out.println(msg);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			Actor actor=new Actor();
//			actor.setAname("Sahid");actor.setCategory("hero");
//			List<Actor> list = actorservice.showActorsByData(actor);
//			list.forEach(System.out::println);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
		try {
			Actor actor = actorservice.fetchActorById(1);
			System.out.println(actor);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
