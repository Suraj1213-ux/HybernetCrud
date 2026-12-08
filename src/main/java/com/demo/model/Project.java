package com.demo.model;

import java.util.Objects;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Project {
	    @Id
         private int pid;
         private String pname;
         private float duration;
         @ManyToMany(mappedBy="projset")
         Set<Employee> empset;
		 public Project() {
			super();
		 }
		 public Project(int pid, String pname, float duration, Set<Employee> empset) {
			super();
			this.pid = pid;
			this.pname = pname;
			this.duration = duration;
			this.empset = empset;
		 }
		 
		 public Project(int pid, String pname, float duration) {
			super();
			this.pid = pid;
			this.pname = pname;
			this.duration = duration;
		}
		 public int getPid() {
			 return pid;
		 }
		 public void setPid(int pid) {
			 this.pid = pid;
		 }
		 public String getPname() {
			 return pname;
		 }
		 public void setPname(String pname) {
			 this.pname = pname;
		 }
		 public float getDuration() {
			 return duration;
		 }
		 public void setDuration(float duration) {
			 this.duration = duration;
		 }
		 
		 @Override
		public int hashCode() {
			return Objects.hash(pid);
		}
		 @Override
		 public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Project other = (Project) obj;
			return pid == other.pid;
		 }
		 public Set<Employee> getEmpset() {
			 return empset;
		 }
		 public void setEmpset(Set<Employee> empset) {
			 this.empset = empset;
		 }
		 @Override
		 public String toString() {
			return "Project [pid=" + pid + ", pname=" + pname + ", duration=" + duration +  "]";
		 }
         
}
