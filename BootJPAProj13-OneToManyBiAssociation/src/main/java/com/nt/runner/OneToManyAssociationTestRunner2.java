package com.nt.runner;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.IPLPlayer;
import com.nt.entity.IPLTeam;
import com.nt.service.IIPLLeagueMgmtService;

@Component
public class OneToManyAssociationTestRunner2 implements CommandLineRunner {
	@Autowired
	private IIPLLeagueMgmtService leagueService;

	@Override
	public void run(String... args) throws Exception {
//		try {
//			String msg = leagueService.deleteTeamItsPlayer(2);
//			System.out.println(msg );
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			String msg = leagueService.deleteAllPlayersAndThereTeams(100,101);
//			System.out.println(msg );
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			String msg = leagueService.deleteAllPlayersOfATeams(4);
//			System.out.println(msg );
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			String msg = leagueService.deletePlayerFromATeam(104,3);
//			System.out.println(msg );
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
		try {
			IPLPlayer iplPlayer = new IPLPlayer("Rajat", "Madhya Pradesh", 1000000.0);
			String msg = leagueService.addNewPlayerToTheExistingTeam(iplPlayer, 3);
			System.out.println(msg );
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
