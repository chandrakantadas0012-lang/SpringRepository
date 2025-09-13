package com.nt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.ActorEntity;
import com.nt.repository.IActorRepository;
import com.nt.vo.ActorVO;

@Service
public class ActorMgmtServiceImpl implements IActorMgmtService{
	@Autowired
	private IActorRepository actorRepo;

	@Override
	public List<ActorVO> showAllActors() {
		List<ActorEntity> listEntity = actorRepo.findAll();
		List<ActorVO> listVO=new ArrayList();
		listEntity.forEach(entity->{
			ActorVO vo=new ActorVO();
			BeanUtils.copyProperties(entity,vo);
			listVO.add(vo);
		});
		return listVO;
	}
	
	@Override
	public String registerActor(ActorVO vo) {
		ActorEntity entity=new ActorEntity();
		BeanUtils.copyProperties(vo,entity);
		entity.setCreatedBy(System.getProperty("os.name"));
		int idVal=actorRepo.save(entity).getAid();
		return "Actor Obj is Saved With the ID value::"+idVal;
	}
	
	@Override
	public ActorVO showActorById(int id) {
		ActorEntity entity=actorRepo.findById(id).orElseThrow(()->new ActorNotFoundException("Invalid Id"));
		ActorVO vo=new ActorVO();
		BeanUtils.copyProperties(entity, vo);
		return vo;
	}
	
	@Override
	public String updateActor(ActorVO vo) {
		ActorEntity entity=actorRepo.findById(vo.getAid()).orElseThrow(()->new ActorNotFoundException("Invalid Id"));
		BeanUtils.copyProperties(vo, entity);
		actorRepo.save(entity);
		return vo.getAid()+" Actor Details Are Updated"; 
	}
	
	@Override
	public String deleteActor(int id) {
		ActorEntity entity = actorRepo.findById(id).orElseThrow(()->new ActorNotFoundException("Invalid Id"));
		actorRepo.delete(entity);
		return id+" Actor is Deleted";
	}
}
