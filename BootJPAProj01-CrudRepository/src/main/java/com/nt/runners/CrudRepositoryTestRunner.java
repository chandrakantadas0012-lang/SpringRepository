package com.nt.runners;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Actor;
import com.nt.service.IActorMgmtService;

@Component
public class CrudRepositoryTestRunner implements CommandLineRunner {
	@Autowired
	private IActorMgmtService actorService;
	
	@Override
	public void run(String... args) throws Exception {
		try {
			Actor actor4=new Actor();
			actor4.setAname("Piku");
			actor4.setAddrs("Odisha");
			actor4.setCategory("Hero");
			actor4.setFee(100000.00);
			String msg=actorService.registerActor(actor4);
			System.out.println(msg);
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			Actor actor1 = new Actor("RK singh","mumbai","hero",900000.0);
			Actor actor2 = new Actor("RK Kapoor","mumbai","hero",1200000.0);
			Actor actor3 = new Actor("Sahid","mumbai","hero",1100000.0);
			String msg=actorService.registerActor(List.of(actor1,actor2,actor3));
			System.out.println(msg);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
//		try {
////			Long l=actorService.showActorsCount();
////			System.out.println(l);
//			String msg = actorService.isActorExistById(952);
//			System.out.println(msg);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			  Iterable<Actor> showAllActors = actorService.showAllActors();
//			  showAllActors.forEach(System.out::println);
//			  System.out.println("+===============+");
//			  showAllActors.forEach(actor->System.out.println(actor));
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			Iterable<Actor> list=actorService.showActorByIds(List.of(952,953,1002));
//			list.forEach(actor->System.out.println(actor));
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			Optional<Actor> opt=actorService.showActorById(102);
//			if(opt.isPresent()) {
//				System.out.println("Actor Details are::"+opt.get());
//			}
//			else {
//				System.out.println("Actor is not found");
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			Actor actorById = actorService.findActorById(952);
//			System.out.println(actorById);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			Actor actorById = actorService.findActorById(102);
//			System.out.println(actorById);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			Actor actorById = actorService.fetchActorById(952);
//			System.out.println(actorById);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			String msg=actorService.UpdateActorFee(952, 10);
//			System.out.println(msg); 
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			String msg=actorService.registerOrUpdateActor(new Actor(102,"Muna","Banglore","Hero",100000.0));
//			System.out.println(msg); 
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			String msg = actorService.removeActorById(102);
//			System.out.println(msg);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			String msg = actorService.removeActor(new Actor(952,"xxx","xx","x",58376.0));
//			System.out.println(msg);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			String msg = actorService.RemoveActorByIds(List.of(952,953,1000));
//			System.out.println(msg);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			String msg = actorService.RemoveAllActor();
//			System.out.println(msg);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
	}

}
