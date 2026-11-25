package com.app.streamhigh;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
	private String name;
	private List<String> skills;

	public Employee(String name, List<String> skills) {
		super();
		this.name = name;
		this.skills = skills;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getSkills() {
		return skills;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

	// Assume constructor and getters are available.

}

public class FlatMapWithStream1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Employee> employees = Arrays.asList(new Employee("Raj", Arrays.asList("Java", "Spring")),
				new Employee("Priya", Arrays.asList("SQL", "AWS")),
				new Employee("Kumar", Arrays.asList("Java", "Docker")));

		List<String> listResult = employees.stream().flatMap(n -> n.getSkills().stream()).sorted().distinct()
				.collect(Collectors.toList());

		System.out.println(listResult);

	}

}
