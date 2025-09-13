package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Actor;
import com.nt.service.IActorMgmtService;

@Component
public class PLSQLTestRunner implements CommandLineRunner {
	@Autowired
	private IActorMgmtService service;
	/**
	 *
	 */
	@Override
	public void run(String... args) throws Exception {
		try {
			List<Actor> list=service.showActorBycategories("hero", "Comedian", "Heroine");
			list.forEach(System.out::println);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
