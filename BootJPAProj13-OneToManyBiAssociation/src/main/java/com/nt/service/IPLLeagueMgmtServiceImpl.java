package com.nt.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.IPLPlayer;
import com.nt.entity.IPLTeam;
import com.nt.repository.IIPLPlayerRepository;
import com.nt.repository.IIPLTeamRepository;

@Service
public class IPLLeagueMgmtServiceImpl implements IIPLLeagueMgmtService {
	@Autowired
	private IIPLTeamRepository teamRepo;
	
	@Autowired
	private IIPLPlayerRepository playerRepo;
	
	@Override
	public String resisterIPLTeam(IPLTeam team) {
		int idVal=teamRepo.save(team).getTid();
		return "Team Saved Having Player With The ID Value::"+idVal;
	}

	@Override
	public String resisterIPLPlayres(Iterable<IPLPlayer> list ) {
		List<IPLPlayer> savedList = playerRepo.saveAll(list);
		List<Integer> ids = savedList.stream().map(IPLPlayer::getPid).collect(Collectors.toList());
		return ids.size()+"Players and there team is saved with id values::"+ids;
	}

	@Override
	public List<IPLTeam> showAllTeamAndPlayers() {
		List<IPLTeam> list = teamRepo.findAll();
		return list;
	}

	@Override
	public List<IPLPlayer> showAllPlayersAndTeams() {
		return playerRepo.findAll();
	}

	@Override
	public String deleteTeamItsPlayer(int tid) {
		teamRepo.findById(tid).orElseThrow(()->new IllegalArgumentException("Invalid ID"));
		teamRepo.deleteById(tid);
		return tid+"Team And Its Player Are Deleted";
	}

	@Override
	public String deleteAllPlayersAndThereTeams(int pid1, int pid2) {
		List<IPLPlayer> list = playerRepo.findAllById(List.of(pid1,pid2));
		playerRepo.deleteAll(list);
		return list.size()+"Player And There Resptive is Deleted";
	}

	@Override
	public String deleteAllPlayersOfATeams(int tid) {
		IPLTeam team = teamRepo.findById(tid).orElseThrow(()->new IllegalArgumentException("Invalid ID"));
		Set<IPLPlayer> players = team.getPlayers();
		players.forEach(pl->{
			pl.setTeam(null);
		});
		playerRepo.deleteAllInBatch(players);
		return players.size()+" no. of Players Are Deleted";
	}

	@Override
	public String deletePlayerFromATeam(int pid, int tid) {
		IPLTeam team = teamRepo.findById(tid).orElseThrow(()->new IllegalArgumentException("invalid ID"));
		IPLPlayer player = playerRepo.findById(pid).orElseThrow(()->new IllegalArgumentException("invalid ID"));
		player.setTeam(null);
		playerRepo.save(player);
		playerRepo.delete(player);
		return pid+" Player Is Removed From "+tid+" team";
	}

	@Override
	public String addNewPlayerToTheExistingTeam(IPLPlayer player, int tid) {
		 IPLTeam team = teamRepo.findById(tid).orElseThrow(()->new IllegalArgumentException("Invalid ID"));
		 Set<IPLPlayer> players = team.getPlayers();
		 players.add(player);
		 teamRepo.save(team);
		return tid+" Team Added With New Player";
	}

}
