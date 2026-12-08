package com.demo.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.demo.model.Employee;
import com.demo.model.Project;

public class ProjectDaoImpl implements ProjectDao {
    static SessionFactory sf;
    static {
    	sf=HBUtil.getMySessionFactory();
    }
	@Override
	public boolean saveProject(Project p) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		session.persist(p);
		tr.commit();
		session.close();
		return true;
	}
	@Override
	public boolean removeProject(int pid) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		Project p=session.find(Project.class, pid);
		if(p!=null) {
			  for (Employee e : p.getEmpset()) {
				  //remove employee-project assiciation by deleting project object from employees projectset
                  //add hashCode and equals method in project class 
				  e.getProjset().remove(p);
              }

		   session.remove(p);
		    tr.commit();
		   session.close();
		    return true;
		}
		tr.commit();
		session.close();
		return false;
		
	}
	@Override
	public boolean updateProject(int pid, String pname, float duration) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		Project p=session.find(Project.class, pid);
		if(p!=null) {
		   p.setPname(pname);
		   p.setDuration(duration);
		    tr.commit();
		   session.close();
		    return true;
		}
		tr.commit();
		session.close();
		return false;
	}
	@Override
	public Project findById(int id) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		Project p=session.find(Project.class, id);
		tr.commit();
		session.close();
		return p;
	}
	@Override
	public List<Project> findAllProjects() {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		 List<Project> list =session.createQuery("from Project", Project.class).list();
        tr.commit();
        session.close();
       return list;
		
	}

}
