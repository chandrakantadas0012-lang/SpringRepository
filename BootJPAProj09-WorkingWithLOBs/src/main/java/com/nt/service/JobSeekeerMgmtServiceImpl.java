package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.JobSeeker;
import com.nt.repository.IJobSeekerRepository;

@Service
public class JobSeekeerMgmtServiceImpl implements IJobSeekerMgmtService{
	@Autowired
	private IJobSeekerRepository jsRepo;
	@Override
	public String resisterJobSeeker(JobSeeker seeker) {
		Integer jsid = jsRepo.save(seeker).getJsid();
		return "Job Seeker Is Register with ID value "+jsid;
	}

}
