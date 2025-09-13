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

//@Component
public class OneToManyAssociationTestRunner1 implements CommandLineRunner {
	@Autowired
	private IIPLLeagueMgmtService leagueService;

	@Override
	public void run(String... args) throws Exception {
//		try {
//			List<IPLTeam> list = leagueService.showAllTeamAndPlayers();
//			list.forEach(team->{
//				System.out.println("Team::"+team);
//				Set<IPLPlayer> players = team.getPlayers();
//				players.forEach(player->{
//					System.out.println("player"+player);
//				});
//				System.out.println("=======================");
//			});
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
		try {
			List<IPLPlayer> list = leagueService.showAllPlayersAndTeams();
			list.forEach(player->{
				System.out.println("player::"+player);
				System.out.println("Team::"+player.getTeam());
				System.out.println("=======================");
			});
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}
