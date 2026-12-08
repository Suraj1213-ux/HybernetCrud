package com.demo.service;

import java.util.List;
import java.util.Scanner;

import com.demo.dao.DeptDao;
import com.demo.dao.DeptDaoImpl;
import com.demo.model.Department;
import com.mysql.cj.Session;

public class DeptServiceImpl  implements DeptService{
         private DeptDao ddao;

		 public DeptServiceImpl() {
			super();
			this.ddao = new DeptDaoImpl();
		 }

		 @Override
		 public void addDepartment() {
			 Scanner sc=new Scanner(System.in);
			 System.out.print("Enter department name: ");
		     String name = sc.next();

		        System.out.print("Enter location: ");
		        String location = sc.next();
		        Department d = new Department(name, location);
			    ddao.saveDepartment(d);
			
		 }

		 @Override
		 public boolean deleteDepartment(int did) {
			return ddao.removeDept(did);
			
		 }

		 @Override
		 public List<Department> listDepartments() {
			return ddao.findAllDept();
		 }

		 @Override
		 public boolean modifyDepartment(int did, String dname, String loc) {
			return ddao.updateDepartment(did,dname,loc);
		 }

		 @Override
		 public Department getDeptById(int did) {
			return ddao.findById(did);
		 }
         
}
