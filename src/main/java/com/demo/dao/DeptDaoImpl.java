package com.demo.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.demo.model.Department;

public class DeptDaoImpl implements DeptDao{
         static SessionFactory sf;
         static {
        	 sf=HBUtil.getMySessionFactory();
         }
		 @Override
		 public void saveDepartment(Department d) {
			try(Session session=sf.openSession()){
				Transaction tr=session.beginTransaction();
				session.persist(d);
				tr.commit();
			
		 }catch(Exception e) {
			     e.printStackTrace();
			 }
		 }
		 @Override
		 public boolean removeDept(int did) {
			Session session=sf.openSession();
			Transaction tr=session.beginTransaction();
			//to bring department into session , in state persistent 
			Department d=session.find(Department.class, did);
			if(d!=null) {
				         //remove department
			            session.remove(d);   
			            tr.commit();
			            session.close();
			            return true;
			}else {
				 tr.commit();
		            session.close();
		            return false;
			}
		 }
		 @Override
		 public List<Department> findAllDept() {
			Session session=sf.openSession();
			Transaction tr=session.beginTransaction();
			//Query q=session.createQuery("from Department");
			//List<Department> dlist=q.list()
			List<Department> dlist=session.createQuery("from Department").list();
			tr.commit();
			session.close();
			return dlist;
		 }
		 
		 @Override
		 public boolean updateDepartment(int did, String dname, String loc) {
			 Session session=sf.openSession();
				Transaction tr=session.beginTransaction();
				Department d=session.find(Department.class, did);
				if(d!=null) {
					d.setDname(dname);
					d.setDloc(loc);
					tr.commit();
					session.close();
					return true;
				}
				tr.commit();
				session.close();
				return false;
		 }
		 @Override
		 public Department findById(int did) {
			    Session session=sf.openSession();
				Transaction tr=session.beginTransaction();
				Department d=session.find(Department.class, did);
				tr.commit();
				session.close();
				return d;
		 }
}




