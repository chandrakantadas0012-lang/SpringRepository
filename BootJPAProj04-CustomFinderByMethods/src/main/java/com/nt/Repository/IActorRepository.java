package com.nt.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Actor;


public interface IActorRepository extends JpaRepository<Actor, Integer> {
	public List<Actor> findByCategoryEquals(String category);
	public Iterable<Actor> getByCategoryIs(String category);
	public Iterable<Actor> readByCategoryIs(String category);
	public Iterable<Actor> findByFeeBetween(double fee1,double fee2);
	public Iterable<Actor> findByAnameStartsWith(char c);
	public Iterable<Actor> findByAnameEndsWith(char c);
	public Iterable<Actor> findByAnameContains(String s);
	public Iterable<Actor> findByCategoryIn(List<String> list);
	public Iterable<Actor> findByAnameLikeOrderByAnameAsc(String chars);
	public Iterable<Actor> findByAnameLikeIgnoreCase(String chars);
	public Iterable<Actor> findByAnameInAndFeeBetweenOrderByAnameAsc(List<String> name,double fee1,double fee2);
}
