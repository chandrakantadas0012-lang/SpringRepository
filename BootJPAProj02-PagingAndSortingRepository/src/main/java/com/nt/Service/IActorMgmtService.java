package com.nt.Service;

import org.springframework.data.domain.Page;

import com.nt.entity.Actor;

public interface IActorMgmtService {
	public Iterable<Actor> showAllBySorting(boolean ascOrder,String...props);
	public Page<Actor> showActorByPageNo(int pageNo,int size);
	public Page<Actor> showActorByPageNoAndSorted(int pageNo,int size,boolean ascOrder,String...props);
	public void showActorByPagination(int size);
}
