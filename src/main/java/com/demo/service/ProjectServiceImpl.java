package com.demo.service;

import java.util.List;
import java.util.Scanner;

import com.demo.dao.ProjectDao;
import com.demo.dao.ProjectDaoImpl;
import com.demo.model.Project;

public class ProjectServiceImpl implements ProjectService{
	  private ProjectDao pdao;

	  public ProjectServiceImpl() {
		super();
		this.pdao =new ProjectDaoImpl();
	  }

	  @Override
	  public boolean addProject() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter pid");
		int pid=sc.nextInt();
		System.out.println("enter pname");
		String pname=sc.next();
		System.out.println("enter duration");
		float duration=sc.nextFloat();
		Project p=new Project(pid,pname,duration);
		return pdao.saveProject(p);
	  }

	  @Override
	  public boolean deleteProject(int pid) {
		 return pdao.removeProject(pid);
	  }

	  @Override
	  public boolean modifyProject(int pid, String pname, float duration) {
		   return pdao.updateProject(pid,pname,duration);
	  }

	  @Override
	  public Project viewProject(int id) {
		return pdao.findById(id);
	  }

	  @Override
	  public List<Project> listProjects() {
		return pdao.findAllProjects();
	  }
	  

}
