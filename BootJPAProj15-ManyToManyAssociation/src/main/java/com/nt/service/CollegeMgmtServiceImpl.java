package com.nt.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.Spliterator;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Faculty;
import com.nt.entity.Student;
import com.nt.repository.IFacultyRepository;
import com.nt.repository.IStudentRepository;

import jakarta.transaction.Transactional;

@Service
public class CollegeMgmtServiceImpl implements ICollegeMgmtService {
	@Autowired
	private IFacultyRepository facultyrepo;
	
	@Autowired
	private IStudentRepository studentrepo;
	
	
	@Override
	public String registerFacultiesAndStudents(Iterable<Faculty> list) {
		List<Faculty> savedList = facultyrepo.saveAll(list);
		long count=StreamSupport.stream(savedList.spliterator(), true).count();
		return count+" no. of faculties and their students are saved";
	}


	@Override
	public String registerStudentsAndFaculties(Iterable<Student> list) {
		Iterable<Student> savedList=studentrepo.saveAll(list);
		long count=StreamSupport.stream(savedList.spliterator(), true).count();
		return count+" no. of students and faculties their  are saved";
	}


	@Override
	public Iterable<Faculty> showFacultiesAndTheirStudents() {
		return facultyrepo.findAll();
	}


	@Override
	@Transactional 
	public String removeStudentsFromAFaculty(Iterable<Integer> sids, int fid) {
		
			List<Student> list=studentrepo.findAllById(sids);
			Faculty fac= facultyrepo.findById(fid).orElseThrow(()->new IllegalArgumentException("Invalid ID"));
			Set<Student> students = fac.getStudents();
			students.removeAll(list);
			facultyrepo.save(fac);
			return "Removed "+sids+" Students From "+fid+" faculty";
		
	}

}
