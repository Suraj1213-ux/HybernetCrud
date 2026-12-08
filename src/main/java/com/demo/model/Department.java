package com.demo.model;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Department {
	     @Id
	     @GeneratedValue
         private int deptid;
         private String dname;
         private String dloc;
         //CascadeType.PERSIST --->save department should save employees also
         //oephanRemoval=true ---->that automatically deletes a child entity from the database when it is removed from the parent's collection.
         @OneToMany(mappedBy="dept",orphanRemoval = true)//,fetch=FetchType.EAGER)
         Set<Employee> empset;
		 public Department() {
			super();
		 }
		 public Department( String dname, String dloc, Set<Employee> empset) {
			super();
			//this.deptid = deptid;
			this.dname = dname;
			this.dloc = dloc;
			this.empset = empset;
		 }
		 
		 public Department(String dname, String dloc) {
			super();
			this.dname = dname;
			this.dloc = dloc;
		}
		 public int getDeptid() {
			 return deptid;
		 }
		 public void setDeptid(int deptid) {
			 this.deptid = deptid;
		 }
		 public String getDname() {
			 return dname;
		 }
		 public void setDname(String dname) {
			 this.dname = dname;
		 }
		 public String getDloc() {
			 return dloc;
		 }
		 public void setDloc(String dloc) {
			 this.dloc = dloc;
		 }
		 public Set<Employee> getEmpset() {
			 return empset;
		 }
		 public void setEmpset(Set<Employee> empset) {
			 this.empset = empset;
		 }
		 @Override
		 public String toString() {
			return "Department [deptid=" + deptid + ", dname=" + dname + ", dloc=" + dloc + "]";
		 }
         
}
