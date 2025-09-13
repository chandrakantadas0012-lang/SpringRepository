package com.nt.service;

import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.nt.Repository.IActorRepository;
import com.nt.entity.Actor;

@Service
public class ActorMgmtServiceImpl implements IActorMgmtService {
	
	@Autowired
	private IActorRepository actorRepo;
	
	@Override
	public String removeActorByIdsInBatch(List<Integer> ids) {
		Iterable<Actor> it = actorRepo.findAllById(ids);
		long count = StreamSupport.stream(it.spliterator(), false).count();
		if(count>0) {
			actorRepo.deleteAllByIdInBatch(ids);
			return count+" no. of Actors Are Found And Deleted";
		}
		return "Actor Not Found";
	}

	@Override
	public List<Actor> showActorsByData(Actor actor) {
		Example<Actor> example=Example.of(actor);
		List<Actor> list = actorRepo.findAll(example);
		return list;
	}

	@Override
	public Actor showActorById(int id) {
		
		return actorRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
	}
	
	@Override
	public Actor fetchActorById(int id) {
		Actor actor = actorRepo.getReferenceById(id);
		return actor;
	}

}
