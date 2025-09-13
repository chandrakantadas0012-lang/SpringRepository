package com.nt.service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Actor;
import com.nt.error.ActorNotFoundException;
import com.nt.repository.IActorRepository;

@Service()
public class ActorMgmtServiceImpl implements IActorMgmtService {
	@Autowired
	private IActorRepository actorRepo;
	
	@Override
	public String registerActor(Actor actor) {
		//save the object
		Actor saveActor=actorRepo.save(actor);
		int idVal=saveActor.getAid();
		return "Actor is registered with the id value::"+idVal;
	}

	@Override
	public long showActorsCount() {
		long count=actorRepo.count();
		return count;
	}

	@Override
	public String registerActor(List<Actor> list) {
		Iterable<Actor> actorList=actorRepo.saveAll(list);
		List<Integer> ids=new ArrayList<Integer>();
		actorList.forEach(actor->{
			ids.add(actor.getAid());
		});
		return ids.size()+" no.of actor are saved with the id Value";
	}
//	@Override
//	public String registerActor(List<Actor> list) {
//		Iterable<Actor> actorList=actorRepo.saveAll(list);
//		List<Integer> ids=StreamSupport.stream(actorList.spliterator(), false).map(Actor::getAid).collect(Collectors.toList());
//		
//		return ids.size()+" no.of actor are saved with the id Value";
//	}

	@Override
	public String isActorExistById(int id) {
		boolean flag=actorRepo.existsById(id);
		return flag==true?id+" Id Is AVilable":id+"Actor is Not Found";
	}

	@Override
	public Iterable<Actor> showAllActors() {
		Iterable<Actor> list=actorRepo.findAll();
		Iterable<Actor> list1 = StreamSupport.stream(list.spliterator(), false).sorted((a1,a2)->a1.getAname().compareTo(a2.getAname())).collect(Collectors.toList());
		return list1;
	}

	@Override
	public Iterable<Actor> showActorByIds(Iterable<Integer> ids) { 
		return actorRepo.findAllById(ids);
	}

	@Override
	public Optional<Actor> showActorById(int id) {
		Optional<Actor> opt=actorRepo.findById(id);
		return opt;
	}

	@Override
	public Actor findActorById(int id) {
		return actorRepo.findById(id).orElseThrow(()->new ActorNotFoundException("Invalid Id"));
//		if(opt.isPresent()) {
//			Actor actor=opt.get();
//			return actor;
//		}
//		else {
//			throw new ActorNotFoundException("Invalid Id");
//		}
	}

	@Override
	public Actor fetchActorById(int id) {
		
		return actorRepo.findById(id).orElse(new Actor(01,"Local Actor","hyd","Artist",50000.00));
	}

	@Override
	public String UpdateActorFee(int id, float hikePercentage) {
		Optional<Actor> opt=actorRepo.findById(id);
		if(opt.isPresent()) {
			Actor actor = opt.get();
			double newFee=actor.getFee()+(actor.getFee()*hikePercentage/100);
			actor.setFee(newFee);
			actorRepo.save(actor);
			return id+"Actor Fee is Updated To "+newFee;
		}
		return id+"Actor Is Not Found For Updation";
	}

	@Override
	public String registerOrUpdateActor(Actor actor) {
		boolean flag=actorRepo.existsById(actor.getAid());
		actorRepo.save(actor);
	
		return flag?"Actor Details Are Updated":"Actor Details Are Save/Resister";
	}

	@Override
	public String removeActorById(int id) {
		Optional<Actor> opt=actorRepo.findById(id);
		if(opt.isPresent()) {
			actorRepo.deleteById(id);
			return id+" Actor is Found And Deleted";
		}
		return id+" Actor is Not Found For Deletion";
	}

	@Override
	public String removeActor(Actor actor) {
		boolean flag = actorRepo.existsById(actor.getAid());
		if(flag) {
			actorRepo.delete(actor);
			return " Actor is Found And Deleted";
		}
		return " Actor is Not Found For Deletion";
	}

	@Override
	public String RemoveActorByIds(List<Integer> id) {
		Iterable<Actor> itr=actorRepo.findAllById(id);
		long count=StreamSupport.stream(itr.spliterator(), false).count();
		actorRepo.deleteAllById(id);
		return count==0?"No Record Found":count+" no. of Records Are Deleted";
	}

	@Override
	public String RemoveAllActor() {
		long count=actorRepo.count();
		actorRepo.deleteAll();
		return count==0?"No Record Found":count+" no. of Records Are Deleted";
	}

}
