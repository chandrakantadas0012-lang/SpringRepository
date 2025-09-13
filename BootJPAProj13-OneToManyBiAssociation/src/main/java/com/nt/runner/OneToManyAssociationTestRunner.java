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
public class OneToManyAssociationTestRunner implements CommandLineRunner {
	@Autowired
	private IIPLLeagueMgmtService leagueService;
	
	@Override
	public void run(String... args) throws Exception {
		try {
			IPLTeam team=new IPLTeam("RCB","United Spirits Limited","Rajat Patidar");
			IPLPlayer player1=new IPLPlayer("Virat Kohli","Delhi",180000000.0);
			IPLPlayer player2=new IPLPlayer("Rajat Patidar"," Madhya Pradesh.",110000000.0);
//			IPLPlayer player3=new IPLPlayer("Virat Kohli","Delhi",180000000.0);
//			IPLPlayer player4=new IPLPlayer("Virat Kohli","Delhi",180000000.0);
//			IPLPlayer player5=new IPLPlayer("Virat Kohli","Delhi",180000000.0);
			player1.setTeam(team);player2.setTeam(team);
			team.setPlayers(Set.of(player1,player2));
			String msg = leagueService.resisterIPLTeam(team);
			System.out.println(msg);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		try {
			IPLTeam team=new IPLTeam("SRH","Kavyan","Cummins");
			IPLPlayer player1=new IPLPlayer("Cummins","Australia",180000000.0);
			IPLPlayer player2=new IPLPlayer("Klassan","SA",110000000.0);
			player1.setTeam(team);
			player2.setTeam(team);
			Set<IPLPlayer> players=new HashSet<IPLPlayer>();
			players.add(player1);
			players.add(player2);
			team.setPlayers(players);
			String msg = leagueService.resisterIPLPlayres(players);
			System.out.println(msg);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
