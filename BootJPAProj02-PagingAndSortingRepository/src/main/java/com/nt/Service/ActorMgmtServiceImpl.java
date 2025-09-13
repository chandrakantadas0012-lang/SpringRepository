package com.nt.Service;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nt.entity.Actor;
import com.nt.repository.IActorRepository;

@Service
public class ActorMgmtServiceImpl implements IActorMgmtService {
	@Autowired
	private IActorRepository actorRepo;
	@Override
	public Iterable<Actor> showAllBySorting(boolean ascOrder, String... props) {
		Sort sort=Sort.by(ascOrder?Sort.Direction.ASC:Sort.Direction.DESC, props);
		Iterable<Actor> it=actorRepo.findAll(sort);
		return it;
	}
	@Override
	public Page<Actor> showActorByPageNo(int pageNo, int size) {
		PageRequest of = PageRequest.of(pageNo, size);
		Page<Actor> all = actorRepo.findAll(of);
		return all;
	}
	@Override
	public Page<Actor> showActorByPageNoAndSorted(int pageNo, int size, boolean ascOrder, String... props) {
		Sort sort = Sort.by(ascOrder?Sort.Direction.ASC:Sort.Direction.DESC,props);
		Pageable pageable=PageRequest.of(pageNo, size, sort);
		Page<Actor> all = actorRepo.findAll(pageable);
		return all;
	}
	@Override
	public void showActorByPagination(int size) {
		
		long count = actorRepo.count();
		Long totalPage=count/size;
		if(count%size!=0)totalPage++;
		for(int i=0;totalPage>i;i++) {
			Pageable pageable = PageRequest.of(i, size);
			Page<Actor> all = actorRepo.findAll(pageable);
			System.out.println("Page No::"+(all.getNumber()+1)+"/"+all.getTotalPages());
			all.forEach(System.out::println);
		}
		
	}

}
