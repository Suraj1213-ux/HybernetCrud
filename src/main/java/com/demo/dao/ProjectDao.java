package com.demo.dao;

import java.util.List;

import com.demo.model.Project;

public interface ProjectDao {

	boolean saveProject(Project p);

	boolean removeProject(int pid);

	boolean updateProject(int pid, String pname, float duration);

	Project findById(int id);

	List<Project> findAllProjects();

}
