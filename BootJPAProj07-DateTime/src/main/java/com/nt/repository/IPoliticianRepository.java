package com.nt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nt.entity.Politician;

public interface IPoliticianRepository extends JpaRepository<Politician, Integer>{
	@Query(value = "select round((sysdate-dob)/365.25,2) from Politician where P_ID=:id",nativeQuery=true)
	public float fetchPoliticianMembershipAgeById(int id);
	
	@Query(value = "select pname,round((sysdate-dob)/365.25,2) from Politician", nativeQuery = true)
	public List<Object[]> fetchPoliticianNameAgeDetails();
}
