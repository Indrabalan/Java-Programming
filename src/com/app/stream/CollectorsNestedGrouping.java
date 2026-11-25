package com.app.stream;

import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Employee1 {

	int id;
	String name;
	int salary;
	String department;

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	String gender;

	public Employee1(int id, String name, String department, String gender, int salary) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.gender = gender;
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
}

public class CollectorsNestedGrouping {
	public static void main(String[] args) {

		List<Employee1> employeeObj = Arrays.asList(new Employee1(101, "Indran", "IT", "Male", 50000),
				new Employee1(102, "Rahul", "HR", "Male", 60000), new Employee1(103, "Arun", "IT", "Male", 70000),
				new Employee1(104, "Priya", "Finance", "Female", 80000),
				new Employee1(105, "Karthik", "HR", "Male", 55000), new Employee1(106, "Anitha", "IT", "Female", 65000),
				new Employee1(107, "Divya", "IT", "Female", 75000), new Employee1(108, "Sneha", "HR", "Female", 58000));

//		Map<String, Map<String, List<Employee1>>> result = employeeObj.stream()
//				.collect(Collectors.groupingBy(Employee1::getDepartment,Collectors.groupingBy(Employee1::getGender)));
//
////		System.out.println(result);
//		
//		result.forEach((department, genderMap) -> {
//		    System.out.println("Department: " + department);
//
//		    genderMap.forEach((gender, employees) -> {
//		        System.out.println("  " + gender + ":");
//
//		        employees.forEach(employee ->
//		            System.out.println("    " + employee.getName())
//		        );
//		    });
//		});

		Map<String, Map<String, Long>> result = employeeObj.stream().collect(Collectors.groupingBy(
				Employee1::getDepartment, Collectors.groupingBy(Employee1::getGender, Collectors.counting())));

		System.out.println(result);

	}

}
