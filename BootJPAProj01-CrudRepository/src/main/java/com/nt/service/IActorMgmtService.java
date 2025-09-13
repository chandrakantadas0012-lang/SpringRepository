package com.nt.service;

import java.util.List;
import java.util.Optional;

import com.nt.entity.Actor;

public interface IActorMgmtService {
	public String registerActor(Actor actor); 
	public long showActorsCount();
	public String registerActor(List<Actor> list);
	public String isActorExistById(int id);
	public Iterable<Actor> showAllActors(); 
	public Iterable<Actor> showActorByIds(Iterable<Integer> ids);
	public Optional<Actor> showActorById(int id);
	public Actor findActorById(int id);
	public Actor fetchActorById(int id);
	public String UpdateActorFee(int id,float hikePercentage);
	public String registerOrUpdateActor(Actor actor);
	public String removeActorById(int id);
	public String removeActor(Actor actor);
	public String RemoveActorByIds(List<Integer> id);
	public String RemoveAllActor();
}
