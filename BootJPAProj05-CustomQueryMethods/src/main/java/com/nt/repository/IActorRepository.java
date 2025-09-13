package com.nt.repository;

//import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.nt.entity.Actor;

@Repository
public interface IActorRepository extends JpaRepository<Actor, Integer>{
//	@Query("from Actor where fee>=?1	 and fee<?2 order by fee")
//	@Query("from Actor where fee>=:min	 and fee<:end order by fee")
//	@Query("select ac from com.nt.entity.Actor ac where ac.fee>=:start and ac.fee<=?2 order by fee")
//	public List<Actor> showActorByFee(double start,double end);
	
	@Query("from Actor where category in(:cat1,:cat2,:cat3)")
	public List<Actor> showActorByCategories(String cat1,String cat2,String cat3);
	
	@Query("select aid,aname,category from Actor where category in(:cat1,:cat2,:cat3)")
	public List<Object[]> showActorDataByCategories(String cat1,String cat2,String cat3);
	
	@Query("select fee from Actor where category in(:cat1,:cat2,:cat3)")
	public List<Double> showActorFeeByCategories(String cat1,String cat2,String cat3);
	
	@Query("from Actor where aname=:name")
	public Actor fetchActorByName(String name);
	
	@Query("select aid,aname,category from Actor where aname=:name")
	public Object fetchDataActorByName(String name);
	
	@Query("select fee from Actor where aname=:name")
	public Double fetchFeeActorByName(String name);
	
	@Query("select count(distinct category) from Actor")
	public long getUniqueActorCategoryCount();
	
	@Query("select count(*),avg(fee),Max(fee),min(fee),sum(fee) from Actor")
	public Object showActorAggregateData();
	
	@Query("update Actor set fee = fee + (fee * :hikePercentage / 100) where category in(:cat1,:cat2)")
	@Modifying
	@Transactional
	public int updateActorFeeByCategory(double hikePercentage,String cat1,String cat2);
	
	@Query("delete from Actor where fee between :fee1 and :fee2")
	@Modifying
	@Transactional
	public int deleteActorByFeeRange(double fee1,double fee2);
	
	@Query(value="select sysdate from dual",nativeQuery=true)
	public LocalDateTime showSysDateTime();
	
	
}
