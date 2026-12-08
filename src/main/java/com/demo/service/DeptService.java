package com.demo.service;

import java.util.List;

import com.demo.model.Department;

public interface DeptService {

	void addDepartment();

	boolean deleteDepartment(int did);

	List<Department> listDepartments();

	boolean modifyDepartment(int did, String dname, String loc);

	Department getDeptById(int did);

}
