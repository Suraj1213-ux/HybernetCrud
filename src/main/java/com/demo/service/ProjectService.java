package com.demo.service;

import java.util.List;

import com.demo.model.Project;

public interface ProjectService {

	boolean addProject();

	boolean deleteProject(int pid);

	boolean modifyProject(int pid, String pname, float duration);

	Project viewProject(int pid);

	List<Project> listProjects();

}
