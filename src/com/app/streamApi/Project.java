package com.app.streamApi;

import java.util.*;

class Project {

	private String name;
	private List<String> technologies;

	public Project(String name, List<String> technologies) {
		this.name = name;
		this.technologies = technologies;
	}

	public String getName() {
		return name;
	}

	public List<String> getTechnologies() {
		return technologies;
	}
}
