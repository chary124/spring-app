package com.example.models;

import jakarta.annotation.Nonnull;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "dept3")
public class Department {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer deptId;
	
	
	@Nonnull
	private String deptName;
	
	
	@JsonIgnore
	@OneToMany(mappedBy = "department",cascade = CascadeType.ALL)
	private List<Employee> emp;


	@Override
	public String toString() {
		return "Department [deptId=" + deptId + ", deptName=" + deptName + ", emp=" + emp + "]";
	}


	public Integer getDeptId() {
		return deptId;
	}


	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}


	public String getDeptName() {
		return deptName;
	}


	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}


	public List<Employee> getEmp() {
		return emp;
	}


	public void setEmp(List<Employee> emp) {
		this.emp = emp;
	}


	public Department(Integer deptId, String deptName, List<Employee> emp) 
	{
		super();
		this.deptId = deptId;
		this.deptName = deptName;
		this.emp = emp;
	}
	
	
	public Department()
	{}

}
