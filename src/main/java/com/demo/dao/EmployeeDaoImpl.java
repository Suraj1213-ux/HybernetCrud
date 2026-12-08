package com.demo.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.demo.model.Department;
import com.demo.model.Employee;
import com.demo.model.Project;



public class EmployeeDaoImpl implements EmployeeDao{
       static SessionFactory sf;
       static {
    	   sf=HBUtil.getMySessionFactory();
       }
	   @Override
	   public boolean saveEmployee(Employee e, int deptid, List<Integer> pidlist) {
		      Session session=sf.openSession();
		      Transaction tr=session.beginTransaction();
		      Department d=session.find(Department.class, deptid);
		      //add employee in department empset
		      d.getEmpset().add(e);
		       //assign department to emp
		      e.setDept(d);
		     for(Integer pid:pidlist) {
		    	 Project p=session.find(Project.class, pid);
		    	 e.getProjset().add(p);
		     }		      
		      session.persist(e);
		      tr.commit();
		      session.close();
		      return true;
	   }
	   @Override
	   public boolean removeEmployee(int eid) {
		       Session session=sf.openSession();
		      Transaction tr=session.beginTransaction();
		      Employee e=session.find(Employee.class,eid);
		      if(e!=null) {
		           session.remove(e);
		           tr.commit();
		           session.close();
		           return true;
		      }
		      tr.commit();
	           session.close();
	           return false;
	   }
	   @Override
	   public boolean updateEmployee(int eid, double sal, int did, int pid) {
		   Session session=sf.openSession();
		   Transaction tr=session.beginTransaction();
		   Employee e=session.find(Employee.class, eid);
		   if(e!=null) {
				   e.setSal(sal);
				   Department d=session.find(Department.class, did);
				   // Update both sides of relationship,remove Employee from old department
		           //add hashCode and equals method in Employee class
				  // e.getDept().getEmpset().remove(e);
				   e.setDept(d);
				   Project p=session.find(Project.class, pid);
				   e.getProjset().add(p);
				   tr.commit();
				   session.close();
				   return true;
		   }
		   tr.commit();
		   session.close();
		   return false;
		  
	   }
	   @Override
	   public Employee findById(int eid) {
		   Session session=sf.openSession();
		   Transaction tr=session.beginTransaction();
		   Employee e=session.find(Employee.class, eid);
		   tr.commit();
		   session.close();
		   return e;
	   }
	   @Override
	   public List<Employee> findAllEmployees() {
		   Session session=sf.openSession();
		   Transaction tr=session.beginTransaction();
		   List<Employee> elist=session.createQuery("from Employee").list();
		   tr.commit();
		   session.close();
		   return elist;
	   }
	   
}
