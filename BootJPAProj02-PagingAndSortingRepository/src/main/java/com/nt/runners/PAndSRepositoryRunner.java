package com.nt.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.Service.IActorMgmtService;

@Component
public class PAndSRepositoryRunner implements CommandLineRunner {
	@Autowired
	public IActorMgmtService actorService;
	@Override
	public void run(String... args) throws Exception {
//		try {
//			Iterable<Actor> showAllBySorting = actorService.showAllBySorting(false, "aname","fee","category");
//			showAllBySorting.forEach(System.out::println);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			Page<Actor> page = actorService.showActorByPageNo(1, 3);
//			page.forEach(System.out::println);
//			System.out.println("Page No ::"+(page.getNumber()+1)+"/"+page.getTotalPages());
//			System.out.println("Is a Current Page First Page::"+page.isFirst());
//			System.out.println("Is a Current Page Last Page::"+page.isLast());
//			System.out.println("Is a Current Page has gat the next Page::"+page.hasNext());
//			System.out.println("Is a Current Page has gat the Previous Page::"+page.hasPrevious());
//			System.out.println("No of Elements(Records) In Current Page::"+page.getNumberOfElements());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			Page<Actor> page = actorService.showActorByPageNoAndSorted(1, 4, true, "aname","fee");
//			page.forEach(System.out::println);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
		try {
			actorService.showActorByPagination(2);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
