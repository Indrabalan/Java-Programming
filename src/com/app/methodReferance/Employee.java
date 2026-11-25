package com.app.methodReferance;

import com.app.optional.Department;

public class Employee {

	private String name;

	private Department department;

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public Employee(String name, Department department2) {
		this.name = name;
		this.department = department2;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
