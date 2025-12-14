package com.CruidProject.Cruidproject.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.CruidProject.Cruidproject.entity.Studenten;
import com.CruidProject.Cruidproject.repository.StudentRepo;
@Service
public class ImpService implements stuService {
	StudentRepo studentRepo; 
 public ImpService(StudentRepo studentRepo) {
		super();
		this.studentRepo = studentRepo;
	}
@Override
 public Studenten insertdata(Studenten studenten) {
	
	return studentRepo.save(studenten);
	 
 }
@Override
public List<Studenten> getAllData() {
	
	return studentRepo.findAll();
}
@Override
public Studenten Update(int id, Studenten studenten) {
   Studenten existing=studentRepo.findById(id).get();
   existing.setEmail(studenten.getEmail());
   existing.setName(studenten.getName());
   existing.setSubjects(studenten.getSubjects());
   Studenten updated=studentRepo.save(existing);
	return updated;
}
@Override
public void delete(int id) {
	Studenten existing=studentRepo.findById(id).get();
	studentRepo.delete(existing);
	
}
}
