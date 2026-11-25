package com.app.streamApi;

import java.util.*;

public class Exercise26 {

	public static void main(String[] args) {

		List<Employee2> employees = Arrays.asList(
				new Employee2("Indran",
						Arrays.asList(new Project("Claims", Arrays.asList("Java", "Spring Boot", "Oracle")),
								new Project("Billing", Arrays.asList("Java", "Kafka", "PostgreSQL")))),

				new Employee2("Arun", Arrays.asList(new Project("Billing", Arrays.asList("Java", "Kafka", "Docker")),
						new Project("Reporting", Arrays.asList("Python", "AWS")))));

		employees.stream().flatMap(n -> n.getProjects().stream()).flatMap(n -> n.getTechnologies().stream()).distinct()
				.forEach(System.out::println);

	}
}
