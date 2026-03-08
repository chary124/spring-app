package com.example.models;

import org.hibernate.annotations.ManyToAny;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="emp3")
public class Employee {
	
	
	public Employee(Integer id, String name, Double sal, Department department) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
		this.department = department;
	}
	
	public Employee() {}


	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Double getSal() {
		return this.sal;
	}


	public void setSal(Double sal) {
		this.sal = sal;
	}


	public Department getDepartment() {
		return department;
	}


	public void setDepartment(Department department) {
		this.department = department;
	}


	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	@Nonnull
	private String name;
	
	private Double sal;
	
	
	@ManyToOne
	@JoinColumn(name = "dept_id")
	private Department department;
	
	
	

}
