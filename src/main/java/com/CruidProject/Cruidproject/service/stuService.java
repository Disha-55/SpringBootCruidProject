package com.CruidProject.Cruidproject.service;

import java.util.List;

import com.CruidProject.Cruidproject.entity.Studenten;

public interface stuService {
 public Studenten insertdata(Studenten studenten);
 public List<Studenten>getAllData();
 public Studenten Update(int id,Studenten studenten);
 public void delete(int id);
}
