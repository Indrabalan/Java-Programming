package com.app.streamApi;

import java.util.*;

public class Employee1 {

	private String name;

	private List<String> listOfSkills;

	public Employee1(String name, List<String> skills) {
		this.name = name;
		this.listOfSkills = skills;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getListOfSkills() {
		return listOfSkills;
	}

	public void setListOfSkills(List<String> listOfSkills) {
		this.listOfSkills = listOfSkills;
	}

}
