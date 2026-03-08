package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.models.Department;


@Repository
public interface DeptRepo extends JpaRepository<Department, Integer>{

}
