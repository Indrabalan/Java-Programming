package com.app.stream;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsGroupingWithSummarizingInt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Employee> employees = Arrays.asList(new Employee(101, "Indran", "IT", 50000),
				new Employee(102, "Rahul", "HR", 60000), new Employee(103, "Arun", "IT", 70000),
				new Employee(104, "Priya", "Finance", 80000), new Employee(105, "Karthik", "HR", 55000),
				new Employee(106, "Anitha", "IT", 65000));

		Map<String, IntSummaryStatistics> result = employees.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.summarizingInt(Employee::getSalary)));
		
		
		System.out.println(result);

	}

}
