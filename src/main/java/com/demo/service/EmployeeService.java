package com.demo.service;

import java.util.List;

import com.demo.model.Employee;

public interface EmployeeService {

	boolean addEmployee();

	boolean deleteEmployee(int eid);

	boolean modifyEmployee(int eid, double sal, int did, int pid);

	Employee getById(int eid);

	List<Employee> listEmployees();

}
