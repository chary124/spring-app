package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.models.Employee;


@Repository
public interface EmpRepo extends JpaRepository<Employee, Integer> {

}
