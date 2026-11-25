package com.app.optional;

import java.util.Optional;

import com.app.methodReferance.Employee;

public class Exercise11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee obj = new Employee("Indran", "IT");

		Optional<Employee> employeeOptional = Optional.ofNullable(obj);

		String result = employeeOptional.map(Employee::getDepartment).orElse("Unknown");

		System.out.println(result);

	}

}
