package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Actor;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;

@Service
public class ActorMgmtServiceImpl implements IActorMgmtService {
	@Autowired
	private EntityManager manager;
	@Override
	public List<Actor> showActorBycategories(String cat1, String cat2, String cat3) {
		StoredProcedureQuery query=manager.createStoredProcedureQuery("P_GET_ACTORS_BY_CATEGORY",Actor.class);
		query.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter(2, String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter(3, String.class, ParameterMode.IN);
//		query.registerStoredProcedureParameter(4, Object.class, ParameterMode.REF_CURSOR);
		query.setParameter(1, cat1);
		query.setParameter(2, cat2);
		query.setParameter(3, cat3);
		List<Actor> list=query.getResultList();
		return list ;
	}

}
