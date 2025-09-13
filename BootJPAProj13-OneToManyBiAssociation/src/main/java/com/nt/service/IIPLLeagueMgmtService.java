package com.nt.service;

import java.util.List;
import java.util.Set;

import com.nt.entity.IPLPlayer;
import com.nt.entity.IPLTeam;

public interface IIPLLeagueMgmtService {
	public String resisterIPLTeam(IPLTeam team);
	public String resisterIPLPlayres(Iterable<IPLPlayer> list);
	public List<IPLTeam> showAllTeamAndPlayers();
	public List<IPLPlayer> showAllPlayersAndTeams();
	public String deleteTeamItsPlayer(int tid);
	public String deleteAllPlayersAndThereTeams(int pid1,int pid2);
	public String deleteAllPlayersOfATeams(int tid);
	public String deletePlayerFromATeam(int pid,int tid);
	public String addNewPlayerToTheExistingTeam(IPLPlayer player,int tid);
}
