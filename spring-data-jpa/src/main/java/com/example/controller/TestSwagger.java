package com.example.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.models.Department;
import com.example.repo.DeptRepo;

@RestController
public class TestSwagger {
	
	
	@Autowired
	private DeptRepo repo;
	
	@GetMapping("/get")
	public String Hello()
	{
		return "Good Morning";
	}
	
	@PostMapping("/dept")
	public ResponseEntity<String> insertdepi(@RequestBody Department dept)
	{
		repo.save(dept);
		
		return new ResponseEntity("Department inserted",HttpStatus.OK);
	}
	
	@GetMapping("/h")
	public ResponseEntity<String> A()
	{
		return new ResponseEntity("Created",HttpStatus.CREATED);
	}
	
      
    @GetMapping("/getAll")
    public ResponseEntity<List<Department>> deptGetAll()
    {
    	List<Department> li = repo.findAll();
    	
    	return ResponseEntity.status(HttpStatus.OK).body(li);
    }

//	@PostMapping("/department")
//	public ResponseEntity<Department> insertDept(@RequestBody Department dept) {
//	    Department savedDept = repo.save(dept);
//	    return ResponseEntity.status(HttpStatus.CREATED).body(savedDept);
//	}
}
