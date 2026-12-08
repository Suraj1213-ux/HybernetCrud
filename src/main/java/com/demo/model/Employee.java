package com.demo.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
public class Employee {
	  @Id
       private int eid;
       private String ename;
       private double sal;
       public Department getDept() {
		return dept;
	}
	   public void setDept(Department dept) {
		   this.dept = dept;
	   }
	   @ManyToMany
       //This is needed only if you want to change join table name and column names, it is optional
       @JoinTable(name="emp_proj",joinColumns= {@JoinColumn(referencedColumnName="eid")},inverseJoinColumns= {@JoinColumn(referencedColumnName="pid")})
       private Set<Project> projset;
       @ManyToOne
       private Department dept;
	   public Employee() {
		super();
		this.projset=new HashSet<>();
	   }
	   
	   public Employee(int eid, String ename, double sal) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.sal = sal;
		this.projset=new HashSet<>();
	}
	   public Employee(int eid, String ename, double sal, Set<Project> projset) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.sal = sal;
		this.projset = projset;
	   }
	   
	   public Employee(int eid, String ename, double sal, Department dept) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.sal = sal;
		this.dept = dept;
		this.projset=new HashSet<>();
	}
	   public int getEid() {
		   return eid;
	   }
	   public void setEid(int eid) {
		   this.eid = eid;
	   }
	   public String getEname() {
		   return ename;
	   }
	   public void setEname(String ename) {
		   this.ename = ename;
	   }
	   public double getSal() {
		   return sal;
	   }
	   public void setSal(double sal) {
		   this.sal = sal;
	   }
	   public Set<Project> getProjset() {
		   return projset;
	   }
	   public void setProjset(Set<Project> projset) {
		   this.projset = projset;
	   }
	   
	   @Override
	public int hashCode() {
		return Objects.hash(eid);
	}
	   @Override
	   public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return eid == other.eid;
	   }
	   @Override
	   public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", sal=" + sal +  "]";
	   }
       
}
