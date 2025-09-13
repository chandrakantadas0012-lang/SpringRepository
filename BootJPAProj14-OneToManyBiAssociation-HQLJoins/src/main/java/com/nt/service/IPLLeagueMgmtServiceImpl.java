package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.repository.IIPLPlayerRepository;
import com.nt.repository.IIPLTeamRepository;

@Service
public class IPLLeagueMgmtServiceImpl implements IIPLLeagueMgmtService {
	@Autowired
	private IIPLTeamRepository teamRepo;
	
	@Autowired
	private IIPLPlayerRepository playerRepo;

	@Override
	public List<Object[]> fetchTeamAndPlayersDataUsingjoins() {
		return teamRepo.showTeamAndPlayersDataUsingJoins();
	}
	
	

}
