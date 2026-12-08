package com.demo.dao;

import java.util.List;

import com.demo.model.Employee;

public interface EmployeeDao {

	boolean saveEmployee(Employee e, int deptid, List<Integer> pidlist);

	boolean removeEmployee(int eid);

	boolean updateEmployee(int eid, double sal, int did, int pid);

	Employee findById(int eid);

	List<Employee> findAllEmployees();

}
