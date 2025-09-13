package com.nt.runner;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.service.IIPLLeagueMgmtService;

@Component
public class HQLJoinstestRunner implements CommandLineRunner {
	@Autowired
	private IIPLLeagueMgmtService leagueService;

	@Override
	public void run(String... args) throws Exception {
		try {
			List<Object[]> list=leagueService.fetchTeamAndPlayersDataUsingjoins();
			list.forEach(row->{
				System.out.println(Arrays.toString(row));
			});
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
