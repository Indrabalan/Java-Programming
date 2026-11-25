package com.app.stream;

import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsGrouping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Employee> employees = Arrays.asList(new Employee(101, "Indran", "IT"), new Employee(102, "Rahul", "HR"),
				new Employee(103, "Arun", "IT"), new Employee(104, "Priya", "Finance"),
				new Employee(105, "Karthik", "HR"), new Employee(106, "Anitha", "IT"));

//		Map<String, List<Employee>> result = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
//
//		result.forEach((department, employee) -> {
//			System.out.println(department);
//			employee.forEach(e -> {
//				System.out.println(e.name);
//			});
//		});

		Map<String, Long> result = employees.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

		System.out.println(result);

	}

}
