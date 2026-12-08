package com.demo.dao;

import java.util.List;

import com.demo.model.Department;

public interface DeptDao {

	void saveDepartment(Department d);

	boolean removeDept(int did);

	List<Department> findAllDept();

	boolean updateDepartment(int did, String dname, String loc);

	Department findById(int did);

}
