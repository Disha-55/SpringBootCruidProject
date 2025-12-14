package com.CruidProject.Cruidproject.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.CruidProject.Cruidproject.entity.Studenten;
import com.CruidProject.Cruidproject.service.stuService;
@RestController
public class StuController {
 stuService stuservice;

public StuController(stuService stuservice) {
	super();
	this.stuservice = stuservice;
}
@PostMapping("/insert")
 public ResponseEntity<Studenten>insertdata(@RequestBody Studenten studenten){
	 Studenten savedd=stuservice.insertdata(studenten);
	 return new ResponseEntity<Studenten>(savedd,HttpStatus.CREATED);
 }
@GetMapping("/all")
public ResponseEntity<List<Studenten>> getAllD(){
	List<Studenten> studenten=stuservice.getAllData();
	return ResponseEntity.ok(studenten);
}
@PutMapping("/Update/{id}")
public ResponseEntity<Studenten>update(@PathVariable int id,@RequestBody Studenten studenten){
	Studenten updateddata=stuservice.Update(id,studenten);
	return new ResponseEntity<Studenten>(updateddata,HttpStatus.OK);
}
@DeleteMapping("/{id}")
public ResponseEntity<Map<String,Boolean>>delete(@PathVariable int id){
	stuservice.delete(id);
	Map<String,Boolean>response=new HashMap<String,Boolean>();
	response.put("DELETED",Boolean.TRUE);
	return ResponseEntity.ok(response);
}
}
