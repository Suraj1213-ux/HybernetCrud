package com.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.demo.dao.DeptDao;
import com.demo.dao.DeptDaoImpl;
import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;
import com.demo.dao.ProjectDao;
import com.demo.dao.ProjectDaoImpl;
import com.demo.model.Department;
import com.demo.model.Employee;
import com.demo.model.Project;

public class EmployeeServiceImpl implements EmployeeService{
         private EmployeeDao edao;

		 public EmployeeServiceImpl() {
			super();
			this.edao = new EmployeeDaoImpl() ;
		 }

		 @Override
		 public boolean addEmployee() {
			    Scanner sc=new Scanner(System.in);
			    System.out.print("Enter employee Id: ");
		        int eid = sc.nextInt   ();
			     System.out.print("Enter employee name: ");
		        String name = sc.next();
		        System.out.print("Enter salary: ");
		        double salary = sc.nextDouble();

		        System.out.print("Enter department ID: ");
		        int deptid = sc.nextInt();

		        System.out.print("Enter number of projects: ");
		        int n = sc.nextInt();
               
                 Employee e = new Employee(eid,name, salary);
                  List<Integer> pidlist=new ArrayList<>();  
		            for (int i = 0; i < n; i++) {
		                System.out.print("Enter project ID: ");
		                int pid = sc.nextInt();
		                pidlist.add(pid);
		            }
                    return edao.saveEmployee(e,deptid,pidlist);
		           
		        
		
		 }

		 @Override
		 public boolean deleteEmployee(int eid) {
			return edao.removeEmployee(eid);
		 }

		 @Override
		 public boolean modifyEmployee(int eid, double sal, int did, int pid) { 
			return edao.updateEmployee(eid,sal,did,pid);
		 }

		 @Override
		 public Employee getById(int eid) {
			return edao.findById(eid);
		 }

		 @Override
		 public List<Employee> listEmployees() {
			  return edao.findAllEmployees();
		 }
         
}
