package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;

@Service
public class LogicMgmtServiceImpl implements ILoginMgmtService {
	@Autowired
	private EntityManager manager;
	@Override
	public String autheticate(String username, String password) {
		StoredProcedureQuery query=manager.createStoredProcedureQuery("p_authentication");
		query.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter(2, String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter(3, String.class, ParameterMode.OUT);
		query.setParameter(1, username);
		query.setParameter(2, password);
		String result=(String) query.getOutputParameterValue(3);
		return result;
	}

}
