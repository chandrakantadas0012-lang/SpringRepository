package com.nt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nt.entity.IPLTeam;

public interface IIPLTeamRepository extends JpaRepository<IPLTeam, Integer> {

	@Query("select t.tid,t.captain,t.owner,t.tname,p.pid,p.paddrs,p.pname,p.price from IPLTeam t right join t.players p")
	public List<Object[]> showTeamAndPlayersDataUsingJoins();
}
