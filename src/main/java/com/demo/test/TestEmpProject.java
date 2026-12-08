package com.demo.test;

import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.dao.HBUtil;
import com.demo.model.Department;
import com.demo.model.Employee;
import com.demo.model.Project;
import com.demo.service.DeptService;
import com.demo.service.DeptServiceImpl;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImpl;
import com.demo.service.ProjectService;
import com.demo.service.ProjectServiceImpl;

public class TestEmpProject {
	static Scanner sc=new Scanner(System.in);
	static ProjectService pservice;
	static DeptService dservice;
	static EmployeeService eservice;
	  static void employeeMenu() {

	        int ch;         
	        do {
	            System.out.println("\n--- Employee Menu ---");
	            System.out.println("1. Add Employee");
	            System.out.println("2. Delete Employee");
	            System.out.println("3. Modify Employee");
	            System.out.println("4. View Employee");
	            System.out.println("5. List Employees");
	            System.out.println("0. Back");

	            ch = sc.nextInt();

	            switch (ch) {
	                case 1:
	                    boolean status=eservice.addEmployee();
	                    if(status) {
	                    	System.out.println("Employee added successfully");
	                    }else {
	                    	System.out.println("Error occured");
	                    }
	                    break;

	                case 2:
	                	System.out.println("Enter employee id to delete");
	                	int eid=sc.nextInt();
	                     status=eservice.deleteEmployee(eid);
	                     if(status) {
		                    	System.out.println("Employee deleted successfully");
		                    }else {
		                    	System.out.println("Not found");
		                    }
	                    break;

	                case 3:
	                	System.out.println("Enter employee id to modify");
	                	eid=sc.nextInt();
	                	System.out.println("Enter new salary");
	                	double sal=sc.nextDouble();
	                	System.out.println("Enter new  department id");
	                	int did=sc.nextInt();
	                	System.out.println("Enter new  project id");
	                	int pid=sc.nextInt();
	                    status=eservice.modifyEmployee(eid,sal,did,pid);
	                    if(status) {
	                    	System.out.println("Employee modified successfully");
	                    }else {
	                    	System.out.println("Not found");
	                    }
	                    break;

	                case 4:
	                	System.out.println("Enter employee id to display");
	                	eid=sc.nextInt();
	                    Employee e=eservice.getById(eid);
	                    if(e!=null) {
	                    	System.out.println(e);
	                    }else {
	                    	System.out.println("Not found");
	                    }
	                    break;

	                case 5:
	                    List<Employee> elist=eservice.listEmployees();
	                    elist.forEach(System.out::println);
	                    break;
	            }

	        } while (ch != 0);
	    }
	public static void projectMenu() {
		 int ch;

	        do {
	            System.out.println("\n--- Project Menu ---");
	            System.out.println("1. Add Project");
	            System.out.println("2. Delete Project");
	            System.out.println("3. Modify Project");
	            System.out.println("4. View Project");
	            System.out.println("5. List Projects");
	            System.out.println("0. Back");
               
	            ch = sc.nextInt();

	            switch (ch) {
	                case 1:
	                    boolean status=pservice.addProject();
	                    if(status) {
	                    	System.out.println("Project added successfully");
	                    	
	                    }else {
	                    	System.out.println("Error occured");
	                    }
	                    break;

	                case 2:
	                	System.out.println("enter pid to delete");
	                	int pid=sc.nextInt();
	                	 status=pservice.deleteProject(pid);
	                	 if(status) {
		                    	System.out.println("Project deleted successfully");
		                    	
		                    }else {
		                    	System.out.println("Not found");
		                    }
	                    break;

	                case 3:
	                	System.out.println("enter pid to modify");
	                	 pid=sc.nextInt();
	                	System.out.println("enter project name");
	                	String pname=sc.next();
	                	System.out.println("enter project duration");
	                	float duration=sc.nextFloat();
	                    status=pservice.modifyProject(pid,pname,duration);
	                    if(status) {
	                    	System.out.println("Project modified successfully");
	                    	
	                    }else {
	                    	System.out.println("Not found");
	                    }
	                    break;

	                case 4:
	                	System.out.println("enter pid to modify");
	                	 pid=sc.nextInt();
	                    Project p=pservice.viewProject(pid);
	                    if(p!=null) {
	                    	System.out.println(p);
	                    }else {
	                    	System.out.println("not found");
	                    }
	                    break;

	                case 5:
	                    List<Project> plist=pservice.listProjects();
	                    plist.forEach(System.out::println);
	                    break;
	            }

	        } while (ch != 0);
	    }

		
		
		
		
		
	
	
    public static void departmentMenu() {
    	int ch;
        
        do {
            System.out.println("\n--- Department Menu ---");
            System.out.println("1. Add Department");
            System.out.println("2. Delete Department");
            System.out.println("3. Modify Department");
            System.out.println("4. View Department");
            System.out.println("5. List Departments");
            System.out.println("0. Back");

            ch = sc.nextInt();
           
            switch (ch) {
                case 1:
                    dservice.addDepartment();
                    break;

                case 2:
                	System.out.println("enter id for delete dept");
                	int did=sc.nextInt();
                	boolean status=dservice.deleteDepartment(did);
                	if(status) {
                		System.out.println("Department deleted");
                	}else {
                		System.out.println("Not found");
                	}
                    break;

                case 3:
                	System.out.println("enter id for modify dept");
                	did=sc.nextInt();
                	System.out.println("enter department name");
                	String dname=sc.next();
                	System.out.println("enter department location");
                	String loc=sc.next();
                     status=dservice.modifyDepartment(did,dname,loc);
                     if(status) {
                 		System.out.println("Department modification done successfully");
                 	}else {
                 		System.out.println("Not found");
                 	}
                    break;

                case 4:
                	System.out.println("enter id for modify dept");
                	did=sc.nextInt();
                	Department d=dservice.getDeptById(did);
                	if(d!=null) {
                		System.out.println(d);
                	}else {
                		System.out.println("Not found");
                	}
                    break;

                case 5:
                   List<Department> dlist=dservice.listDepartments();
                   dlist.forEach(dept->System.out.println(dept.getDname()+dept.getDloc()));
                  
                    break;
            }

        } while (ch != 0);
    }
	public static void main(String[] args) {
		 int choice;
		 pservice=new ProjectServiceImpl();
		 dservice=new DeptServiceImpl();
	     eservice=new EmployeeServiceImpl();  
		 do {
	            System.out.println("\n===== MAIN MENU =====");
	            System.out.println("1. Department Operations");
	            System.out.println("2. Employee Operations");
	            System.out.println("3. Project Operations");
	            System.out.println("0. Exit");

	            System.out.print("Enter choice: ");
	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    departmentMenu();
	                    break;

	                case 2:
	                    employeeMenu();
	                    break;

	                case 3:
	                    projectMenu();
	                    break;

	                case 0:
	                	sc.close();
	                	//close the database connection
	                   HBUtil.shutdown();
	                    System.out.println("Thank you for visiting ...........");
	                    break;

	                default:
	                    System.out.println("Invalid choice");
	            }

	        } while (choice != 0);
	    }
	

}
