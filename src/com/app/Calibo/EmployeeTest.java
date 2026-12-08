package com.app.Calibo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Employee {

	private int id;

	private String name;

	private int salary;

	private String department;

	public Employee(int id, String name, int salary, String departent) {

		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = departent;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getSalary() {
		return salary;
	}

	public String getDepartment() {
		return department;
	}

	public String toString() {
		return id + " - " + name + " - " + salary + " - " + department;
	}

}

public class EmployeeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Employee> employees = Arrays.asList(new Employee(101, "Arun", 45000, "IT"),
				new Employee(102, "Priya", 75000, "Finance"), new Employee(103, "Kumar", 60000, "IT"),
				new Employee(104, "Divya", 75000, "HR"), new Employee(105, "Ravi", 35000, "HR"),
				new Employee(106, "Meena", 90000, "IT"), new Employee(107, "Arun", 60000, "Finance"),
				new Employee(108, "Kavya", 90000, "IT"),

				new Employee(101, "Arun", 45000, "IT"), // Exact duplicate
				new Employee(101, "Arun", 65000, "IT"), // Same ID, different salary
				new Employee(106, "Meena", 85000, "IT") // Same ID, different salary
		);

		employees.stream().collect(Collectors.groupingBy(Employee::getId, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).forEach(n -> {
					System.out.println(n.getKey() + " : " + n.getValue());
				});

		Map<Integer, Long> mapResult = employees.stream()
				.collect(Collectors.groupingBy(Employee::getId, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

		System.out.println(mapResult);

		// Group employee records by duplicate ID

		System.out.println("Group employee records by duplicate ID");

		Map<Integer, List<Employee>> map2 = employees.stream().collect(Collectors.groupingBy(Employee::getId))
				.entrySet().stream().filter(n -> n.getValue().size() > 1)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

		System.out.println(map2);

		// Keep the first record for each employee ID

		Map<Integer, Employee> map3 = employees.stream()
				.collect(Collectors.toMap(Employee::getId, n -> n, (a, b) -> a));

		System.out.println(map3);
		
		
		// keep the Last Records 
		
		
		Map<Integer, Employee> map4 = employees.stream().collect(Collectors.toMap(Employee::getId,n->n, (a,b)->b));
		
		
		System.out.println(map4);
		
		
		//Keep the highest-paid record for each ID
		
		
		Map<Integer,Employee> map5 =  employees.stream().max(Comparator.comparing(Employee::getSalary));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
