package com.app.streamApi;

import java.util.*;

class Employee2 {

	private String name;
	private List<Project> projects;

	public Employee2(String name, List<Project> projects) {
		this.name = name;
		this.projects = projects;
	}

	public String getName() {
		return name;
	}

	public List<Project> getProjects() {
		return projects;
	}
}