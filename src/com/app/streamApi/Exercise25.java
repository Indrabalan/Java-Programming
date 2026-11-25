package com.app.streamApi;

import java.util.*;

public class Exercise25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Employee1> employees = Arrays.asList(
				new Employee1("Indran", Arrays.asList("Java", "Spring Boot", "Docker")),
				new Employee1("Arun", Arrays.asList("Java", "Kafka", "Docker")),
				new Employee1("Kumar", Arrays.asList("Spring Boot", "AWS", "Java")));

		employees.stream().flatMap(n -> n.getListOfSkills().stream()).distinct().forEach(System.out::println);

	}

}
