package com.app.stream;

import java.util.*;
import java.util.stream.*;

public class EmployeeDetails {

	String name;
	int salary;

	EmployeeDetails(String name, int salary) {
		this.name = name;
		this.salary = salary;
	}

	public int getSalary() {
		return salary;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<EmployeeDetails> employeeList = Arrays.asList(

				new EmployeeDetails("A", 30000), new EmployeeDetails("B", 40000), new EmployeeDetails("C", 50000));

//		int result = employeeList.stream().mapToInt(n -> n.getSalary()).sum();
//
//		System.out.println(result);
		
		
		IntSummaryStatistics result  =  employeeList.stream().collect(Collectors.summarizingInt(n->n.getSalary()));
		
		

		System.out.println("Count : " + result.getCount());

		System.out.println("Sum : " + result.getSum());

		System.out.println("Min : " + result.getMin());

		System.out.println("Max : " + result.getMax());

		System.out.println("Average : " + result.getAverage());

	}

}
